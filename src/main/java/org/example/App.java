package org.example;


import java.io.*;
import java.net.URISyntaxException;
import java.net.URL;

public class App
{
    public static void main(String[] args) throws URISyntaxException {
        try {
            // First resolve whisper-cpp prefix path (use brew to locate binary)
            ProcessBuilder pathFinder = new ProcessBuilder("brew", "--prefix", "whisper-cpp");
            Process pathProcess = pathFinder.start();

            String whisperPath;
            try (BufferedReader reader = new BufferedReader(
                    new InputStreamReader(pathProcess.getInputStream()))) {
                whisperPath = reader.readLine();
            }
            pathProcess.waitFor();

            if (whisperPath == null || whisperPath.isBlank()) {
                throw new RuntimeException("Could not locate whisper-cpp via brew.");
            }

            // Build the full whisper-stream command
            String whisperStreamExec = whisperPath + "/bin/whisper-stream";

            URL resourceUrl = App.class.getClassLoader().getResource("models/ggml-tiny.en-q5_1.bin");
            File file = new File(resourceUrl.toURI());
            String modelPath = file.getAbsolutePath();

            System.out.println(modelPath);


            ProcessBuilder pb = new ProcessBuilder(
                    whisperStreamExec,
                    "-m", modelPath,
                    "-l", "en"
            );

            pb.redirectErrorStream(true);
            Process process = pb.start();

            System.out.println("🎤 Listening... speak into your microphone!");

            try (BufferedReader reader = new BufferedReader(
                    new InputStreamReader(process.getInputStream()))) {
                String line;
                while ((line = reader.readLine()) != null) {
                    System.out.println(": " + line);
                }
            }

            int exitCode = process.waitFor();
            System.out.println("Process exited with code " + exitCode);

        } catch (IOException | InterruptedException e) {
            e.printStackTrace();
        }
    }

}

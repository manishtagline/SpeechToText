# Whisper-Cpp Java Stream Example

This Java application demonstrates how to run whisper-stream from [whisper-cpp](https://github.com/ggerganov/whisper.cpp) on macOS. It streams audio from your microphone and prints live transcriptions to the console.

---

brew --version


Here is a **clean, professional README.md prerequisites section** for your Whisper.cpp + Java streaming project.
This covers **macOS, Windows, and Linux** prerequisites only — exactly what you asked.

---

# 📌 Prerequisites

Before running this Java Whisper Streaming application, ensure the following prerequisites are installed for **your operating system**.

---

## 🖥 macOS Prerequisites

### 1. **Homebrew Installed**

Required to install whisper.cpp.

Install Homebrew (if not installed):

```bash
/bin/bash -c "$(curl -fsSL https://raw.githubusercontent.com/Homebrew/install/HEAD/install.sh)"
```

### 2. **Install whisper-cpp via Homebrew**

```bash
brew install whisper-cpp
```

### 3. **Java 17+**

Check version:

```bash
java -version
```

Install if needed:

```bash
brew install openjdk@17
```

---

[//]: # ()
[//]: # (## 🪟 Windows Prerequisites)

[//]: # ()
[//]: # (### 1. **Java 17+**)

[//]: # ()
[//]: # (Download from:)

[//]: # ([https://adoptium.net]&#40;https://adoptium.net&#41;)

[//]: # ()
[//]: # (Verify:)

[//]: # ()
[//]: # (```cmd)

[//]: # (java -version)

[//]: # (```)

[//]: # ()
[//]: # (### 2. **Build whisper.cpp &#40;Windows requires manual build&#41;**)

[//]: # ()
[//]: # (Install MSYS2:)

[//]: # ()
[//]: # ([https://www.msys2.org/]&#40;https://www.msys2.org/&#41;)

[//]: # ()
[//]: # (Inside MSYS2 terminal:)

[//]: # ()
[//]: # (```bash)

[//]: # (pacman -S --needed base-devel mingw-w64-x86_64-toolchain cmake git)

[//]: # (```)

[//]: # ()
[//]: # (Clone and build whisper.cpp:)

[//]: # ()
[//]: # (```bash)

[//]: # (git clone https://github.com/ggerganov/whisper.cpp)

[//]: # (cd whisper.cpp)

[//]: # (mkdir build && cd build)

[//]: # (cmake ..)

[//]: # (make)

[//]: # (```)

[//]: # ()
[//]: # (### 3. **Add whisper-stream.exe to PATH**)

[//]: # ()
[//]: # (Example:)

[//]: # ()
[//]: # (```)

[//]: # (C:\dev\whisper.cpp\build\bin)

[//]: # (```)

[//]: # ()
[//]: # (### 4. **Download Whisper Model**)

[//]: # ()
[//]: # (Place model inside:)

[//]: # ()
[//]: # (```)

[//]: # (src/main/resources/models)

[//]: # (```)

[//]: # ()
[//]: # (---)


## 📁 Project Structure Requirement

Your model must be placed under:

```
src/main/resources/models/ggml-tiny.en-q5_1.bin
```

---

## ✔ Summary Table

| Component              | macOS           | Windows                    | 
| ---------------------- | --------------- | -------------------------- | 
| Java 17+               | ✔ via brew      | ✔ via installer            | 
| whisper.cpp            | ✔ via Homebrew  | ❌ must compile             | 
| Model File             | ✔ auto-download | ✔ manual                   |
| Microphone permissions | ✔ macOS popups  | ✔ Windows privacy settings | 

---

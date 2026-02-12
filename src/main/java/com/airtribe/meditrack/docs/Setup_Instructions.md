# Java Setup Instructions

## Overview
This guide explains how to install and configure Java (JDK) on your system and verify the installation.

---

## 1. Download JDK

1. Visit the official Oracle or OpenJDK website:
   - https://www.oracle.com/java/technologies/downloads/
   - https://adoptium.net/

2. Download the latest **LTS version** (recommended: Java 17 or Java 21).

---

## 2. Install JDK

### Windows
1. Run the downloaded `.exe` installer.
2. Follow the installation wizard.
3. Note the installation path (e.g., `C:\Program Files\Java\jdk-17`).

### macOS
1. Open the `.pkg` file.
2. Follow the installation steps.

### Linux (Ubuntu)
```
sudo apt update
sudo apt install openjdk-17-jdk
```

---

## 3. Set Environment Variables (Windows)

1. Open **System Properties** → Advanced → Environment Variables.
2. Add a new System Variable:
   - Name: `JAVA_HOME`
   - Value: JDK installation path

3. Edit the **Path** variable and add:
```
%JAVA_HOME%\bin
```

---

## 4. Verify Installation

Open terminal or command prompt and run:

```
java -version
javac -version
```

Expected output should show the installed Java version.

---

## 5. Compile and Run a Test Program

Create a file `HelloWorld.java`:

```java
public class HelloWorld {
    public static void main(String[] args) {
        System.out.println("Java setup successful!");
    }
}
```

Compile:
```
javac HelloWorld.java
```

Run:
```
java HelloWorld
```

---

## Notes
- Use LTS versions for stability.
- Ensure `JAVA_HOME` is correctly configured if tools (Maven, Gradle, IDEs) fail to detect Java.

# S1.05 - Java Utils (WishBox Project)

📋 **Description**  
This project contains a collection of Java utility exercises organized by levels.  
All exercises must be executed from the **command line**, not only from the IDE.

---

🎯 **Objectives**
- Understand how Java file and directory APIs work.
- Work with file input/output, serialization, and configuration management.
- Learn to compile and execute Java programs from the terminal.
- Practice recursive directory traversal and file manipulation.
- Use `.properties` configuration files for flexible setup.
- Apply best practices from Sprint 0 and handle cross-platform paths with `File.separator`.

---

🔹🧩 Implementation Summary

 Level 1:
- DirectoryListerService implemented for alphabetical listing.
- DirectoryTreeListerService added for recursive structure visualization.
- DirectoryTreeToFileService created to save directory tree to TXT.
- TextFileReaderService implemented to safely read .txt files.
- SerializerService handles object serialization/deserialization.

Level 2:
- ConfigurableDirectoryTreeToFileService implemented to use config.properties dynamically.
- ConfigLoader reads configurable paths (data.directory, records.file, log.file).

Level 3:
- Encryptor updated to support AES encryption with ECB/CBC modes.
- FileEncryptorService implemented to manage encryption/decryption processes.
- Integration completed in WishService (options 8 and 9 of Main menu).

🛠️ **Technologies Used**
- Java 21
- Apache Maven
- IntelliJ IDEA
- File I/O and Serialization
- Java Properties
- AES Encryption (`javax.crypto` / Apache Commons Crypto)

---


📋 **Requirements**  
To run this project you need:
- Java Development Kit (JDK) **21 or higher**
- IntelliJ IDEA / Eclipse / VS Code with Java and Maven support
- Git

🛠️ **Installation**
1. Ensure JDK 21 or higher is installed.
2. Clone this repository:
   ```bash
   git clone https://github.com/rulon88/S1.05-JavaUtils.git
   ```  
3. Open the project in your preferred IDE.
4. Wait for Maven dependencies to load.

▶️ **Execution**  
From the command line (root folder):
```bash
S105-JavaUtils-runner.bat
```

🌐 **Deployment**  
This project is designed for **local development and testing**.  
No external deployment is required.

---

📦 **Repository**  
Source code available on GitHub:  
🔗 [https://github.com/rulon88/S1.05-JavaUtils](https://github.com/rulon88/S1.05-JavaUtils)

---

🧾 **Delivery Information**

-  Completed up to: **Level 3 (AES Encryption)**
- Developed by: **Emiliano Negro**
- Reviewed by: **Carlos**

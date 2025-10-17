# 🧩 S1.05 - Java Utils

📋 **Description**  
This project contains a collection of Java utility exercises organized by levels.  
All exercises must be executed from the **command line**, not only from the IDE.

Each exercise includes a `readme.txt` file with the necessary commands to compile Java source files (`.java`) into bytecode (`.class`) and to run the programs.

---

🎯 **Objectives**
- Understand how Java file and directory APIs work.
- Work with file input/output, serialization, and configuration management.
- Learn to compile and execute Java programs from the terminal.
- Practice recursive directory traversal and file manipulation.
- Use `.properties` configuration files for flexible setup.
- Apply best practices from Sprint 0 and handle cross-platform paths with `File.separator`.

---

🔹 **Level 1**

📘 **Exercise 1 – Alphabetical Directory Listing**  
Create a Java class that receives a directory path as a parameter and prints the directory contents in alphabetical order.

📘 **Exercise 2 – Recursive Directory Tree Listing**  
Enhance the previous class to list an entire directory tree recursively, showing:
- Whether each item is a directory (D) or file (F)
- Its last modified date

📘 **Exercise 3 – Save Output to TXT File**  
Modify the previous exercise so that the result is saved to a `.txt` file instead of being printed to the console.

📘 **Exercise 4 – Read and Display TXT File**  
Add functionality to read any `.txt` file and display its contents on the console.

📘 **Exercise 5 – Object Serialization**  
Implement functionality to serialize a Java object into a `.ser` file, and then deserialize it back.

---

🔹 **Level 2**

📘 **Exercise 1 – Configuration File**  
Take Exercise 3 from Level 1 and externalize all parameters using a configuration file.

You may use a Java `.properties` file or the Apache Commons Configuration library.  
The configuration must include:
- The directory to read
- The name and path of the output `.txt` file

---

🔹 **Level 3**

📘 **Exercise 1 – Encrypt and Decrypt Files**  
Create a utility to **encrypt and decrypt output files** from previous exercises using the AES algorithm in either:
- ECB mode
- CBC mode

Use `PKCS5Padding` as padding.  
You may use either:
- `javax.crypto` (standard Java API)
- `org.apache.commons.crypto` (Apache library)

---

🛠️ **Technologies Used**
- Java 21
- Apache Maven
- IntelliJ IDEA
- File I/O and Serialization
- Java Properties
- AES Encryption (`javax.crypto` / Apache Commons Crypto)

---

⚙️ **Installation & Execution**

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
Or from your IDE:
- Navigate to the main classes.
- Right-click and select **Run**.

---

🌐 **Deployment**  
This project is designed for **local development and testing**.  
No external deployment is required.

---

📦 **Repository**  
Source code available on GitHub:  
🔗 [https://github.com/rulon88/S1.05-JavaUtils](https://github.com/rulon88/S1.05-JavaUtils)

---

✅ **Author Notes**  
These exercises help consolidate understanding of Java utilities, file management, and configuration.  
Fork it, test it, and extend it as you wish!

**Happy coding! 🚀**

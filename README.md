# BCA Assignment: Java & Dynamic Webpage Design

**Author:** Pratyaksh  
**Student ID:** BCR23052

A collection of programs for the BCA 5th Semester assignment. This project demonstrates proficiency in core Java concepts, GUI development with AWT, networking, database connectivity with JDBC, and basic web page design with HTML.

---

## Assignment Components

- **Core Java:** Demonstrates classes, inheritance, arrays, and exception handling.
- **AWT & Event Handling:** A simple GUI application with interactive components.
- **Networking:** A client-server application using TCP sockets.
- **JDBC:** A program to connect to a MySQL database and insert a record.
- **HTML:** A personal profile page using various HTML tags.

---

## How to Run Each Question

### Question 1: CoreJavaDemo.java

1.  **Compile the Code:**
    ```bash
    javac CoreJavaDemo.java
    ```

2.  **Run the Program:**
    ```bash
    java CoreJavaDemo
    ```

### Question 2: AWTExample.java

1.  **Compile the Code:**
    ```bash
    javac AWTExample.java
    ```

2.  **Run the Program:**
    ```bash
    java AWTExample
    ```

### Question 3 (Part A): Networking

This requires two separate terminals. The server must be started first.

1.  **Run the Server (in Terminal 1):**
    ```bash
    javac TCPServer.java
    java TCPServer
    ```

2.  **Run the Client (in Terminal 2):**
    ```bash
    javac TCPClient.java
    java TCPClient
    ```

### Question 3 (Part B): JDBC

1.  **Prerequisites:**
    - Ensure a MySQL server is running.
    - Create the required database and `students` table.
    - Place the MySQL Connector/J `.jar` file in the project folder.

2.  **Configure the Code:**
    - Open `JDBCInsertDemo.java` and update the database URL, username, and password.

3.  **Compile and Run:**
    - Compile the script:
      ```bash
      javac JDBCInsertDemo.java
      ```
    - Run using the classpath flag to include the driver:
      ```bash
      # Note: Replace the .jar filename with your version
      java -cp ".;mysql-connector-j-8.0.33.jar" JDBCInsertDemo
      ```

### Question 4: profile.html

- This is a static web page.
- Simply open the `profile.html` file in any web browser to view it.

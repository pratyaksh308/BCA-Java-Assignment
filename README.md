# BCA Assignment: Java & Dynamic Webpage Design

**Author:** Pratyaksh  
**Student ID:** BCR23052

This repository contains the source code for the BCA 5th Semester assignment covering Core Java, AWT, Networking, JDBC, and HTML.

---

## How to Run the Code

All Java files can be compiled and run from a standard terminal, provided the JDK is installed.

### Question 1: CoreJavaDemo.java

This program demonstrates inheritance, arrays, and exception handling.

# Compile the code
javac CoreJavaDemo.java

# Run the program
java CoreJavaDemo

###Question 2: AWTExample.java
This program creates a simple AWT window with a button and a text field.

# Compile the code
javac AWTExample.java

# Run the program
java AWTExample

###Question 3 (Part A): Networking (TCPServer & TCPClient)
This requires two separate terminals. Run the server first.

In Terminal 1:
# Compile and run the server
javac TCPServer.java
java TCPServer

In Terminal 2:
# Compile and run the client
javac TCPClient.java
java TCPClient

###Question 3 (Part B): JDBCInsertDemo.java
Prerequisites:

MySQL Server must be running.

A database and a students table must be created.

The MySQL Connector/J .jar file must be in the same folder.

Note: Update the database URL, username, and password in the .java file before running.

# Compile the code
javac JDBCInsertDemo.java

# Run with the MySQL driver in the classpath
# (Replace the .jar filename with your actual driver file)
java -cp ".;mysql-connector-j-8.0.33.jar" JDBCInsertDemo

###Question 4: profile.html
This is a static HTML page. It can be opened directly in any web browser. Simply double-click the profile.html file.

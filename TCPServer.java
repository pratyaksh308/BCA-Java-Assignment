import java.io.*;
import java.net.*;

public class TCPServer {
    public static void main(String[] args) throws IOException {
        System.out.println("Server is starting...");
        // Server listens on port 6789
        ServerSocket welcomeSocket = new ServerSocket(6789);

        try {
            System.out.println("Waiting for a client to connect...");
            Socket connectionSocket = welcomeSocket.accept(); // Wait and accept a connection
            System.out.println("Client connected!");

            // Create streams to read from and write to the client
            BufferedReader inFromClient = new BufferedReader(new InputStreamReader(connectionSocket.getInputStream()));
            DataOutputStream outToClient = new DataOutputStream(connectionSocket.getOutputStream());

            // Receive the message from the client 
            String clientMessage = inFromClient.readLine();
            System.out.println("RECEIVED FROM CLIENT: " + clientMessage);

            // Modify the string (to uppercase) and send it back 
            String serverResponse = clientMessage.toUpperCase() + '\n';
            outToClient.writeBytes(serverResponse);
            System.out.println("SENT TO CLIENT: " + serverResponse.trim());

        } finally {
            welcomeSocket.close(); // Close the server socket
        }
    }
}
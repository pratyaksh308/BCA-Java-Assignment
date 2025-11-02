import java.io.*;
import java.net.*;

public class TCPClient {
    public static void main(String[] args) throws IOException {
        Socket clientSocket = null;
        try { 
            String Pratyaksh_message = "Hello from Pratyaksh"; 

            // Connect to the server on localhost at port 6789
            clientSocket = new Socket("localhost", 6789);
            System.out.println("Connected to the server.");

            // Create streams to send data to and receive data from the server
            DataOutputStream outToServer = new DataOutputStream(clientSocket.getOutputStream());
            BufferedReader inFromServer = new BufferedReader(new InputStreamReader(clientSocket.getInputStream()));

            // Send the message to the server 
            outToServer.writeBytes(Pratyaksh_message + '\n');
            System.out.println("SENT TO SERVER: " + Pratyaksh_message);

            // Read the response from the server 
            String serverResponse = inFromServer.readLine();
            System.out.println("RESPONSE FROM SERVER: " + serverResponse);

        } finally {
            if (clientSocket != null) {
                clientSocket.close(); // Close the client socket
            }
        }
    }
}
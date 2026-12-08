import java.io.BufferedReader;       // Reads text received from the client.
import java.io.IOException;           // Describes input/output errors.
import java.io.InputStreamReader;     // Converts received bytes into characters.
import java.io.PrintWriter;           // Sends text to the client.
import java.net.InetSocketAddress;    // Holds an IP address and port.
import java.net.ServerSocket;         // Listens for incoming TCP connections.
import java.net.Socket;                // Represents one connected client.

public class Server {                  // The class name must match Server.java.
    public static void main(String[] args) {
        int port = 5000;               // Both client and server use this port.

        // Try-with-resources closes the server socket even if an error occurs.
        try (ServerSocket serverSocket = new ServerSocket()) {
            // Bind to local port 5000; Java starts listening as part of bind().
            serverSocket.bind(new InetSocketAddress(port), 10);
            System.out.println("Server listening on port " + port + "...");

            // accept() waits here until one client connects.
            try (Socket clientSocket = serverSocket.accept();
                 // Read text lines sent by the connected client.
                 BufferedReader input = new BufferedReader(
                         new InputStreamReader(clientSocket.getInputStream()));
                 // true makes println() flush the greeting immediately.
                 PrintWriter output = new PrintWriter(clientSocket.getOutputStream(), true)) {

                System.out.println("Client connected: " + clientSocket.getInetAddress());

                // readLine() waits for the client's newline-terminated message.
                String message = input.readLine();
                System.out.println("Client says: " + message);

                // Send one line back; println() adds the newline readLine() expects.
                output.println("Hello Client! Message received.");
            } // The accepted client socket and its streams close here.
        } catch (IOException e) {       // Handle bind, accept, read, or write errors.
            System.out.println("Error: " + e.getMessage());
        }                               // The listening socket closes here.
    }
}


import java.io.*;  // Provides network byte streams and file output, plus IOException.
import java.net.*; // Provides TCP server and connected socket classes.

public class Server { // Receives bytes from the TCP client and saves them to received.txt.

    public static void main(String[] args) { // Java starts running the server here.
        try {
            // Create a listening TCP server socket bound to port 5000.
            // In Java this constructor creates, binds, and starts listening in one step.
            ServerSocket server = new ServerSocket(5000);
            System.out.println("Waiting for client..."); // Tell the user accept() is about to wait.

            // Wait for one client; accept() returns a separate connected socket.
            Socket socket = server.accept();
            System.out.println("Client connected!"); // Report that the client connected.

            // Get bytes arriving from the connected client.
            InputStream in = socket.getInputStream();

            // Create or overwrite received.txt to store the incoming bytes.
            FileOutputStream file = new FileOutputStream("received.txt");

            // Allocate a 4096-byte buffer so data is copied in chunks, not one byte at a time.
            byte[] buffer = new byte[4096];
            // Stores the number of bytes placed into the buffer on each read.
            int bytesRead;

            System.out.println("Receiving file..."); // Tell the user that transfer has started.

            // Read chunks until the client signals end-of-file; read() returns -1 at the end.
            while ((bytesRead = in.read(buffer)) != -1) {
                // Write only the received bytes from this chunk into received.txt.
                file.write(buffer, 0, bytesRead);
            }

            System.out.println("File received successfully!"); // Report that the transfer finished.

            // Close the destination file, the connected client socket, and the listening socket.
            file.close();   // Flushes and closes received.txt.
            socket.close(); // Ends the connection to this client.
            server.close(); // Stops listening for additional clients.

        } catch (IOException e) {
            // Print errors such as port-in-use, missing permissions, or interrupted transfer.
            System.out.println("Error: " + e.getMessage());
        }
    }
}

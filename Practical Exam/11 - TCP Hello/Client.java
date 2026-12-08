
import java.io.*;  // Provides text readers, writers, and input/output error handling.
import java.net.*; // Provides TCP sockets and network addresses.

public class Client { // Client program that sends a greeting to the TCP server.

    public static void main(String[] args) { // Java starts running the program here.
        try {
            // Create a TCP socket and connect to the server at localhost, port 5000.
            // 127.0.0.1 means this same computer; use the server's LAN IP on another computer.
            Socket socket = new Socket("127.0.0.1", 5000);
            System.out.println("Connected to server!"); // Confirm that the TCP connection succeeded.

            // Get the socket's incoming bytes, convert them to characters, and buffer them by line.
            BufferedReader in = new BufferedReader(
                    new InputStreamReader(socket.getInputStream()) // Reads bytes arriving from the server.
            );

            // Get the socket's outgoing stream and wrap it so we can send text lines.
            // 'true' enables auto-flush after println(), sending the message promptly.
            PrintWriter out = new PrintWriter(
                    socket.getOutputStream(), true // Sends bytes to the server.
            );

            // Send a greeting; println() adds a newline that the server's readLine() waits for.
            out.println("Hello Server!");

            // Wait for the server's newline-terminated reply and store it as text.
            String response = in.readLine();
            System.out.println("Server says: " + response); // Display the received reply.

            // Close the input reader, output writer, and TCP connection after the exchange.
            in.close();     // Releases the reader for incoming data.
            out.close();    // Flushes and releases the writer for outgoing data.
            socket.close(); // Ends this client's TCP connection.

        } catch (IOException e) {
            // Show common network or file I/O errors, such as the server not running.
            System.out.println("Error: " + e.getMessage());
        }
    }
}


import java.io.*;  // Provides file and byte-stream classes, plus IOException.
import java.net.*; // Provides TCP socket classes.

public class Client { // Sends the contents of sample.txt to the file server.

    public static void main(String[] args) { // Java starts running the client here.
        try {
            // Create a TCP connection to the server at this computer, port 5000.
            // On another computer, replace 127.0.0.1 with the server's LAN IP address.
            Socket socket = new Socket("127.0.0.1", 5000);
            System.out.println("Connected to server!"); // Report that connect succeeded.

            // Open the source file as bytes; the file must exist in the working directory.
            FileInputStream file = new FileInputStream("sample.txt");

            // Get the socket's outgoing byte stream to send file data to the server.
            OutputStream out = socket.getOutputStream();

            // Allocate a 4096-byte temporary area for each chunk of file data.
            byte[] buffer = new byte[4096];
            // Holds how many bytes were read into the buffer on each loop.
            int bytesRead;

            System.out.println("Sending file..."); // Tell the user that transfer has started.

            // Read a chunk; -1 means the end of the file has been reached.
            while ((bytesRead = file.read(buffer)) != -1) {
                // Send only the bytes actually read, not the unused part of the buffer.
                out.write(buffer, 0, bytesRead);
            }

            // Make sure any buffered outgoing bytes are sent before signaling completion.
            out.flush();

            // Signal end-of-file on this direction; the server's read() will then return -1.
            socket.shutdownOutput();

            System.out.println("File sent successfully!"); // Report that all bytes were sent.

            // Close the source file and then the TCP connection.
            file.close();   // Releases the file opened for reading.
            socket.close(); // Closes the client's network connection.

        } catch (IOException e) {
            // Print the reason for errors such as missing sample.txt or no server listening.
            System.out.println("Error: " + e.getMessage());
        }
    }
}

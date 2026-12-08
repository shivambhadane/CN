
import java.io.*;
import java.net.*;

public class Server {

    public static void main(String[] args) {
        try {
            ServerSocket server = new ServerSocket(5002);
            System.out.println("Server waiting for client...");

            Socket socket = server.accept();
            System.out.println("Client connected!");

            DataInputStream in = new DataInputStream(
                    socket.getInputStream()
            );

            // Receive filename and file size
            String fileName = in.readUTF();
            long fileSize = in.readLong();

            System.out.println("Receiving: " + fileName);
            System.out.println("File size: " + fileSize + " bytes");

            // Create output file
            FileOutputStream file = new FileOutputStream(
                    "received_" + new File(fileName).getName()
            );

            byte[] buffer = new byte[4096];
            long remaining = fileSize;

            // Receive file data
            while (remaining > 0) {
                int bytesRead = in.read(
                        buffer, 0,
                        (int) Math.min(buffer.length, remaining)
                );

                if (bytesRead == -1) {
                    throw new EOFException("File transfer interrupted");
                }

                file.write(buffer, 0, bytesRead);
                remaining -= bytesRead;
            }

            file.close();

            System.out.println("File received successfully!");

            // Send confirmation
            DataOutputStream out = new DataOutputStream(
                    socket.getOutputStream()
            );

            out.writeUTF("File received successfully!");
            out.flush();

            socket.close();
            server.close();

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}


import java.io.*;
import java.net.*;
import java.util.Scanner;

public class Client {

    public static void main(String[] args) {
        try {
            Scanner sc = new Scanner(System.in);

            System.out.print("Enter audio/video file path: ");
            String filePath = sc.nextLine();

            File file = new File(filePath);

            if (!file.exists() || !file.isFile()) {
                System.out.println("File not found!");
                sc.close();
                return;
            }

            // Connect to server
            Socket socket = new Socket("127.0.0.1", 5002);
            System.out.println("Connected to server!");

            DataOutputStream out = new DataOutputStream(
                    socket.getOutputStream()
            );

            // Send filename and file size
            out.writeUTF(file.getName());
            out.writeLong(file.length());

            // Read and send file
            FileInputStream fis = new FileInputStream(file);

            byte[] buffer = new byte[4096];
            int bytesRead;

            System.out.println("Sending file...");

            while ((bytesRead = fis.read(buffer)) != -1) {
                out.write(buffer, 0, bytesRead);
            }

            out.flush();
            fis.close();

            // Receive server confirmation
            DataInputStream in = new DataInputStream(
                    socket.getInputStream()
            );

            String response = in.readUTF();
            System.out.println("Server: " + response);

            System.out.println("Transfer completed!");

            socket.close();
            sc.close();

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}

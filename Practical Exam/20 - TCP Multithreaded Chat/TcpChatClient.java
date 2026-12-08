import java.io.*;
import java.net.*;

public class TcpChatClient {
    public static void main(String[] args) throws IOException {
        Socket socket = new Socket("localhost", 5004);
        Thread reader = new Thread(() -> {
            try (BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()))) {
                String line; while ((line = in.readLine()) != null) System.out.println(line);
            } catch (IOException ignored) { }
        });
        reader.start();
        try (BufferedReader keyboard = new BufferedReader(new InputStreamReader(System.in));
             PrintWriter out = new PrintWriter(socket.getOutputStream(), true)) {
            String line; while ((line = keyboard.readLine()) != null && !line.equals("/quit")) out.println(line);
        } finally { socket.close(); }
    }
}

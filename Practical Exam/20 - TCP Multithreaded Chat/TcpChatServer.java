import java.io.*;
import java.net.*;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;

public class TcpChatServer {
    static final Set<PrintWriter> clients = new CopyOnWriteArraySet<>();
    public static void main(String[] args) throws IOException {
        try (ServerSocket server = new ServerSocket(5004)) {
            System.out.println("Chat server on port 5004");
            while (true) {
                Socket socket = server.accept();
                new Thread(() -> handle(socket)).start();
            }
        }
    }
    static void handle(Socket socket) {
        try (socket;
             BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
             PrintWriter out = new PrintWriter(socket.getOutputStream(), true)) {
            clients.add(out);
            String line;
            while ((line = in.readLine()) != null) {
                for (PrintWriter client : clients) client.println(line);
            }
        } catch (IOException e) { System.out.println("Client disconnected"); }
    }
}

import java.io.*;
import java.net.*;

public class UdpChatClient {
    public static void main(String[] args) throws IOException {
        int port = args.length == 0 ? 5005 : Integer.parseInt(args[0]);
        DatagramSocket socket = new DatagramSocket(port);
        Thread receiver = new Thread(() -> {
            byte[] data = new byte[2048];
            while (!socket.isClosed()) {
                try {
                    DatagramPacket packet = new DatagramPacket(data, data.length);
                    socket.receive(packet);
                    System.out.println("Peer: " + new String(packet.getData(), 0, packet.getLength()));
                } catch (IOException e) { break; }
            }
        });
        receiver.start();
        try (BufferedReader keyboard = new BufferedReader(new InputStreamReader(System.in))) {
            System.out.println("Enter message; /quit exits. Peer port is one less/more: pass it as second argument.");
            String line;
            while ((line = keyboard.readLine()) != null && !line.equals("/quit")) {
                int peerPort = args.length < 2 ? 5006 : Integer.parseInt(args[1]);
                byte[] bytes = line.getBytes();
                socket.send(new DatagramPacket(bytes, bytes.length, InetAddress.getByName("localhost"), peerPort));
            }
        } finally { socket.close(); }
    }
}

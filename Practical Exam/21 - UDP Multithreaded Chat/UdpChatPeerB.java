import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;

// Peer B listens on port 5006 and sends messages to Peer A on port 5005.
public class UdpChatPeerB {
    public static void main(String[] args) throws IOException {
        int myPort = args.length > 0 ? Integer.parseInt(args[0]) : 5006;
        int peerPort = args.length > 1 ? Integer.parseInt(args[1]) : 5005;
        InetAddress peerAddress = InetAddress.getByName("localhost");

        // This socket receives on myPort and sends datagrams to peerPort.
        DatagramSocket socket = new DatagramSocket(myPort);
        System.out.println("Peer B listening on UDP port " + myPort);

        // A separate thread receives messages while the main thread reads keyboard input.
        Thread receiver = new Thread(() -> {
            byte[] buffer = new byte[2048];
            while (!socket.isClosed()) {
                try {
                    DatagramPacket packet = new DatagramPacket(buffer, buffer.length);
                    socket.receive(packet);
                    String message = new String(packet.getData(), 0, packet.getLength());
                    System.out.println("Peer A: " + message);
                } catch (IOException e) {
                    break; // Closing the socket stops the receiver thread.
                }
            }
        });
        receiver.start();

        // The main thread sends each entered line as one UDP datagram.
        try (BufferedReader keyboard = new BufferedReader(new InputStreamReader(System.in))) {
            System.out.println("Type a message; enter /quit to leave.");
            String message;
            while ((message = keyboard.readLine()) != null && !message.equals("/quit")) {
                byte[] data = message.getBytes();
                DatagramPacket packet = new DatagramPacket(data, data.length, peerAddress, peerPort);
                socket.send(packet);
            }
        } finally {
            socket.close(); // Also unblocks receive() so the other thread can finish.
        }
    }
}

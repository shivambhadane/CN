
import java.io.*;
import java.net.*;
import java.util.Scanner;

public class Client {

    static void sendAndWaitForAck(
            DatagramSocket socket,
            byte[] data,
            InetAddress address,
            int port,
            int expectedAck
    ) throws IOException {

        socket.setSoTimeout(1000);

        for (int attempt = 1; attempt <= 10; attempt++) {

            DatagramPacket packet = new DatagramPacket(
                    data, data.length, address, port
            );

            socket.send(packet);

            try {
                while (true) {
                    byte[] ackBuffer = new byte[100];

                    DatagramPacket ack = new DatagramPacket(
                            ackBuffer, ackBuffer.length
                    );

                    socket.receive(ack);

                    if (!ack.getAddress().equals(address)
                            || ack.getPort() != port
                            || ack.getLength() != 4) {
                        continue;
                    }

                    DataInputStream in = new DataInputStream(
                            new ByteArrayInputStream(
                                    ack.getData(),
                                    ack.getOffset(),
                                    ack.getLength()
                            )
                    );

                    int ackSeq = in.readInt();

                    if (ackSeq == expectedAck) {
                        return;
                    }
                }

            } catch (SocketTimeoutException e) {
                System.out.println(
                        "Timeout! Retransmitting packet..."
                );
            }
        }

        throw new IOException("No ACK received after 10 attempts");
    }

    public static void main(String[] args) {
        try {
            Scanner sc = new Scanner(System.in);

            System.out.print("Enter server IP address: ");
            String serverIP = sc.nextLine();

            System.out.print("Enter file path: ");
            String filePath = sc.nextLine();

            File file = new File(filePath);

            if (!file.exists() || !file.isFile()) {
                System.out.println("File not found!");
                sc.close();
                return;
            }

            InetAddress address = InetAddress.getByName(serverIP);
            int port = 5003;

            DatagramSocket socket = new DatagramSocket();

            // Send file metadata
            ByteArrayOutputStream metaBuffer
                    = new ByteArrayOutputStream();

            DataOutputStream metaOut
                    = new DataOutputStream(metaBuffer);

            metaOut.writeUTF(file.getName());
            metaOut.writeLong(file.length());

            sendAndWaitForAck(
                    socket,
                    metaBuffer.toByteArray(),
                    address,
                    port,
                    -1
            );

            // Read and send file in chunks
            FileInputStream fis = new FileInputStream(file);

            byte[] buffer = new byte[1024];
            int bytesRead;
            int seq = 0;

            System.out.println("Sending file...");

            while ((bytesRead = fis.read(buffer)) != -1) {

                ByteArrayOutputStream packetBuffer
                        = new ByteArrayOutputStream();

                DataOutputStream out
                        = new DataOutputStream(packetBuffer);

                out.writeInt(seq);
                out.writeInt(bytesRead);
                out.write(buffer, 0, bytesRead);

                sendAndWaitForAck(
                        socket,
                        packetBuffer.toByteArray(),
                        address,
                        port,
                        seq
                );

                System.out.println("Sent packet: " + seq);
                seq++;
            }

            fis.close();

            System.out.println("File sent successfully!");

            socket.close();
            sc.close();

        } catch (Exception e) {
            System.out.println("Client error: " + e.getMessage());
        }
    }
}

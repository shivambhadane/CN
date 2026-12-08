
import java.io.*;
import java.net.*;

public class Server {

    static void sendAck(DatagramSocket socket,
            InetAddress address, int port, int seq)
            throws IOException {

        ByteArrayOutputStream buffer = new ByteArrayOutputStream();
        DataOutputStream out = new DataOutputStream(buffer);
        out.writeInt(seq);

        byte[] data = buffer.toByteArray();

        DatagramPacket ack = new DatagramPacket(
                data, data.length, address, port
        );

        socket.send(ack);
    }

    public static void main(String[] args) {
        try {
            DatagramSocket socket = new DatagramSocket(5003);
            System.out.println("UDP Server waiting for file...");

            // Receive file metadata
            byte[] metaBuffer = new byte[1200];
            DatagramPacket metaPacket = new DatagramPacket(
                    metaBuffer, metaBuffer.length
            );

            socket.receive(metaPacket);

            InetAddress clientAddress = metaPacket.getAddress();
            int clientPort = metaPacket.getPort();

            byte[] metadata = new byte[metaPacket.getLength()];
            System.arraycopy(
                    metaPacket.getData(), metaPacket.getOffset(),
                    metadata, 0, metaPacket.getLength()
            );

            DataInputStream metaIn = new DataInputStream(
                    new ByteArrayInputStream(metadata)
            );

            String fileName = metaIn.readUTF();
            long fileSize = metaIn.readLong();

            // Avoid using a supplied directory path
            String safeName = new File(fileName).getName();
            String outputName = "received_" + safeName;

            System.out.println("Receiving: " + safeName);
            System.out.println("File size: " + fileSize + " bytes");

            // Acknowledge metadata
            sendAck(socket, clientAddress, clientPort, -1);

            FileOutputStream file = new FileOutputStream(outputName);

            byte[] receiveBuffer = new byte[1200];
            long receivedBytes = 0;
            int expectedSeq = 0;

            // Receive file chunks
            while (receivedBytes < fileSize) {

                DatagramPacket packet = new DatagramPacket(
                        receiveBuffer, receiveBuffer.length
                );

                socket.receive(packet);

                // Handle retransmission of metadata
                if (packet.getAddress().equals(clientAddress)
                        && packet.getPort() == clientPort
                        && packet.getLength() == metadata.length) {

                    boolean same = true;

                    for (int i = 0; i < metadata.length; i++) {
                        if (packet.getData()[packet.getOffset() + i]
                                != metadata[i]) {
                            same = false;
                            break;
                        }
                    }

                    if (same) {
                        sendAck(socket, clientAddress, clientPort, -1);
                        continue;
                    }
                }

                if (!packet.getAddress().equals(clientAddress)
                        || packet.getPort() != clientPort) {
                    continue;
                }

                DataInputStream in = new DataInputStream(
                        new ByteArrayInputStream(
                                packet.getData(),
                                packet.getOffset(),
                                packet.getLength()
                        )
                );

                int seq = in.readInt();
                int length = in.readInt();

                if (length < 0 || length > packet.getLength() - 8) {
                    continue;
                }

                byte[] chunk = new byte[length];
                in.readFully(chunk);

                if (seq == expectedSeq
                        && length <= fileSize - receivedBytes) {

                    file.write(chunk);
                    receivedBytes += length;
                    expectedSeq++;

                    System.out.println(
                            "Received packet: " + seq
                    );
                }

                // ACK the received packet, including duplicates
                if (seq < expectedSeq) {
                    sendAck(socket, clientAddress, clientPort, seq);
                } else {
                    sendAck(
                            socket, clientAddress, clientPort,
                            expectedSeq - 1
                    );
                }
            }

            file.close();

            System.out.println("File received successfully!");
            System.out.println("Saved as: " + outputName);

            socket.close();

        } catch (Exception e) {
            System.out.println("Server error: " + e.getMessage());
        }
    }
}

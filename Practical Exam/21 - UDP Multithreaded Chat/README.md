# UDP Multithreaded Chat

UDP sends independent datagrams rather than creating a connection. Each datagram carries one message to a destination IP and port. UDP does not guarantee delivery or order. Each peer runs a receiver thread while its main thread reads the keyboard and sends messages.

```text
Peer A (listens on 5005) ── message to port 5006 ──> Peer B
Peer A (receiver thread) <── message to port 5005 ── Peer B
```

This is peer-to-peer: there is no central relay server. Peer A binds UDP port 5005 and sends to Peer B on 5006; Peer B binds 5006 and sends to Peer A on 5005. Each program both sends and receives. Messages are not acknowledged or retransmitted, so a lost datagram will not be recovered by this program.

The two programs are [UdpChatClient.java](UdpChatClient.java) (Peer A) and [UdpChatPeerB.java](UdpChatPeerB.java) (Peer B).

## What to do manually on one computer

Compile both peer programs:

```bash
javac UdpChatClient.java UdpChatPeerB.java
```

Open two terminals in this folder. In terminal 1, start Peer A:

```bash
java UdpChatClient 5005 5006
```

In terminal 2, start Peer B:

```bash
java UdpChatPeerB
```

Peer A listens on port 5005 and sends to port 5006. Peer B listens on port 5006 and sends to port 5005. Type a message and press Enter. Use `/quit` to close a peer. Peer A accepts optional `listen-port peer-port` arguments; Peer B uses 5006 and 5005 by default and also accepts those two arguments.

The current Java code sends to `localhost`, so this example is set up for two terminals on the same computer. To use two computers, the sender's destination address must be the other computer's IP address, and UDP must be allowed through the firewall.

## What to observe in Wireshark

Capture on the active interface with display filter `udp.port == 5005 || udp.port == 5006`. Each message should appear as a datagram. Unlike TCP, there is no three-way handshake, stream sequence, or built-in retransmission. The UDP header has source port, destination port, length, and checksum.

## What to write in your manual

Draw both peers and show each listening port and destination port. Record the commands used to launch the peers, a sample message in each direction, and the Wireshark filter. Explain that receiver and sender run concurrently because of the receiver thread. State UDP's limits: packets may be lost, reordered, or duplicated; this code does not add reliability.

## TCP vs UDP chat

| TCP chat | UDP chat |
|---|---|
| Connection-oriented byte stream | Connectionless datagrams |
| Reliable and ordered delivery | No delivery or ordering guarantee |
| Uses line framing in this example | One datagram carries each message |
| More transport handling by TCP | Simpler transport, but app must add recovery if required |

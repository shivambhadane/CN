# 15 — UDP File Transfer

## Main idea

UDP sends separate datagrams. UDP itself does not guarantee delivery, order, or retransmission. The existing program adds these features in Java: packet sequence numbers, acknowledgements (ACKs), a timeout, and retries.

## How this program transfers a file

1. Client sends filename and file size; server replies with ACK `-1`.
2. Client splits the file into chunks of up to 1024 bytes. Each packet contains a sequence number, length, and bytes.
3. Server writes the next expected chunk and ACKs its sequence number.
4. Client waits up to 1 second for the ACK. If none arrives, it retransmits, up to 10 attempts.
5. Server recognizes duplicates and does not write them twice.

```text
metadata → ACK -1 → packet 0 → ACK 0 → packet 1 → ACK 1 …
timeout → resend the packet
```

This is stop-and-wait reliability built on UDP. It works but waits for an ACK after every packet, so it is slower than a sliding-window transfer.

## What to do manually

Use the existing [Client.java](Client.java) and [Server.java](Server.java); do not change them. Compile with `javac Server.java Client.java`. Start `java Server` first (UDP port 5003), then `java Client`. Enter the server IP and a file path. Test a text/script file, then audio and video files. The server saves each as `received_` plus the original filename.

For Wireshark, capture with filter `udp.port == 5003`. Look for metadata, numbered data packets, and ACKs. Run both programs on one computer with `127.0.0.1`, or use the server's LAN IP on a network. Allow UDP port 5003 through the firewall if needed.

## What to record in your manual

Write the chunk size, packet fields, ACK values, timeout, retry count, received file size, and Wireshark filter. Explain that the program adds reliability; raw UDP does not.

## Remember

- TCP has built-in ordering and retransmission; UDP does not.
- Sequence numbers identify packets; ACKs confirm receipt; timeouts trigger retries.
- UDP packet loss can happen; the application must decide how to recover.

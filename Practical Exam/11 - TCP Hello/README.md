# 11 — TCP Hello

## Main idea

A TCP server waits on an IP address and port. A client connects, sends a greeting, and reads the server's reply. TCP delivers an ordered byte stream; this example uses a newline to mark the end of each text message.

## Socket steps

```text
Server: create → bind port 5000/listen → accept → read/write → close
Client: create/connect → write/read → close
```

In Java, `ServerSocket.bind()` starts listening; Java does not have a separate `listen()` method. `accept()` waits for a client. The connected `Socket` is used to exchange data. The client and server must use the same port.

## Existing code

- [Server.java](Server.java) binds port 5000, accepts one client, reads a line, and replies.
- [Client.java](Client.java) connects to `127.0.0.1:5000`, sends a line, and reads the reply.

`127.0.0.1` means this same computer. For two computers, use the server's LAN IP in the client code. `PrintWriter.println()` sends a newline; `BufferedReader.readLine()` waits for that newline.

## Run it

In this folder:

```bash
javac Server.java Client.java
```

Start `java Server` in one terminal, then `java Client` in another. The server should print `Hello Server!`; the client should print `Hello Client! Message received.`

## What to do and record

Run the program once, then explain the order create → bind/listen → accept/connect → exchange → close. For your manual, draw the message flow and write the port, message sent, and reply received. If using two computers, record the server IP and note any firewall setting for TCP port 5000.

## Remember

- `ServerSocket` listens; `Socket` represents a connected endpoint.
- TCP is full-duplex and reliable, but it does not keep application message boundaries.
- The newline is the message boundary in this example.
- If the client cannot connect, check that the server started first and the host/port are correct.

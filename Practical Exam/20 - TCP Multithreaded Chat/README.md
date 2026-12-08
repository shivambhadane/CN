# TCP Multithreaded Chat

TCP chat uses a reliable ordered byte stream to carry text messages. A server accepts connections from multiple clients. It creates a separate handler thread for each client so one client waiting for input does not prevent other clients from chatting. The server broadcasts each received line to the connected clients.

```text
Client A ── TCP connection ─┐       ┌─ handler thread A
Client B ── TCP connection ─┼─ Server ├─ handler thread B → broadcast lines
Client C ── TCP connection ─┘       └─ handler thread C
```

The server's collection of output writers is shared by handler threads. The existing code uses a thread-safe set. Each client also starts a reader thread while its main thread sends keyboard input; this allows incoming messages to appear while the user is typing.

Use the existing [TcpChatServer.java](TcpChatServer.java) and [TcpChatClient.java](TcpChatClient.java); their code is unchanged.

## What to do manually

Compile both existing Java files:

```bash
javac TcpChatServer.java TcpChatClient.java
```

1. Start `java TcpChatServer` in one terminal. It listens on TCP port 5004.
2. Start `java TcpChatClient` in two more terminals.
3. Type a message in one client and press Enter. Confirm it appears in both client terminals.
4. Send a reply from the second client. Type `/quit` in a client to leave.
5. If required, capture on the active interface in Wireshark with filter `tcp.port == 5004`. Observe the connection setup and text data packets.

The current client connects to `localhost`, so the simple instructions use multiple terminals on one computer. For two computers, the client's host must be set to the server computer's LAN IP.

## How to explain the program

- The server's `accept()` loop waits for new clients.
- `new Thread(() -> handle(socket)).start()` gives each accepted socket its own handler.
- A handler reads newline-terminated messages from that client.
- The handler loops through the shared output-writer set and prints the message to each client.
- The client starts one thread to read the server while the main thread reads the keyboard and writes to the server.
- TCP gives ordered bytes, but the program uses line breaks to define message boundaries.

One limitation in the current simple server: its handler does not remove a disconnected client's writer from the shared set. For a short lab demonstration, start a fresh server if stale disconnected clients cause trouble. This is a useful cleanup improvement to mention if asked; the current source remains unchanged.

## What to write in your manual

Draw the server with one handler thread per client. Record the port, number of clients tested, sample messages, and Wireshark filter/result. Explain why a reader thread is needed at the client and why the server uses multiple handlers. Note that this is plain text over TCP and does not encrypt messages.

## TCP compared with UDP chat

TCP chat uses a connection and reliable ordered delivery. UDP chat sends separate datagrams and may need application-level sequence numbers or retries if reliable delivery is required.

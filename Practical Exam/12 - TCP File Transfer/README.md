# 12 — TCP File Transfer

## Main idea

TCP carries reliable, ordered bytes. The client reads a file in chunks and writes those bytes to the socket. The server reads socket bytes and writes them to a new file. Use byte streams because files may contain any byte value; text readers could alter them.

```text
sample.txt → client buffer → TCP connection → server buffer → received.txt
```

The client calls `shutdownOutput()` after sending the last bytes. This tells the server that the file stream has ended. The server's `read()` then returns `-1` and its copy loop stops.

## Existing code

- [Client.java](Client.java) sends `sample.txt` to `127.0.0.1`, port 5000.
- [Server.java](Server.java) listens on port 5000 and saves the data as `received.txt`.

The Hello practical also uses port 5000. Do not run both servers at the same time.

## Run it

```bash
javac Server.java Client.java
```

Place `sample.txt` in this folder. In one terminal run `java Server`; in another run `java Client`. Compare `sample.txt` and `received.txt` after transfer. For two computers, replace `127.0.0.1` with the server's LAN IP.

## What the buffer and shutdown do

- `byte[4096]` holds one chunk at a time, so the whole file is not loaded into memory.
- `write(buffer, 0, bytesRead)` sends only the bytes actually read.
- `flush()` sends any buffered bytes before finishing.
- `shutdownOutput()` signals end-of-file but does not itself close the whole socket.

## What to record in your manual

Draw the data flow. Record the port, buffer size, source filename, received filename, and file sizes. Explain why byte streams are used and how the server detects the end. If required, compare hashes to check that both files match.

## Remember

- `ServerSocket` listens and `accept()` waits for a client.
- `Socket` streams carry bytes in both directions.
- TCP handles retransmission and ordering; the application still needs a way to mark the end of a file.
- If the server waits forever, check that the client called `shutdownOutput()` after sending.

# 14 — TCP Audio and Video File Transfer

## Main idea

To TCP, an audio or video file is just bytes. The current program sends filename, file size, then file bytes in chunks. The server reads exactly the stated size and sends a confirmation.

```text
filename + size + bytes ──TCP──> server file
confirmation            <────── server
```

This is file transfer, not live audio/video streaming.

## Existing code

Use [Client.java](Client.java) and [Server.java](Server.java). The server listens on port 5002 and saves the result as `received_` plus the filename. For a two-computer run, the client must use the receiver's LAN IP instead of `127.0.0.1`.

## What to do manually

Compile with `javac Server.java Client.java`. Start `java Server`, then run `java Client` and enter an audio file path. Repeat with a video file. Compare original and received sizes; if available, compare SHA-256 hashes. Capture with Wireshark filter `tcp.port == 5002` if packet analysis is required.

## Remember

- Byte streams preserve media data; character readers are for text.
- The filename and size tell the server what to call the output and how many bytes to receive.
- TCP is reliable and ordered, but it does not guarantee the received media file is playable; verify the saved file.
- A 4096-byte buffer transfers a chunk at a time, not the whole file at once.

## What to write in your manual

Record filename, size, buffer size, output filename, and whether the file opens. Draw the data flow and note the Wireshark filter and one TCP observation.

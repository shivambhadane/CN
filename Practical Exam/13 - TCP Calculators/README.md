# 13 — TCP Arithmetic Calculator

## Main idea

The client sends an arithmetic request as a text line. The server splits it into number, operator, number; calculates the answer; and sends a reply line.

```text
Client: 12 + 3 ──────────> Server
Client: Result: 15.0 <──── Server
```

The format must match on both sides. This current program supports `+`, `-`, `*`, `/`, and `%`. The server checks for division/modulus by zero.

## Existing code

- [Client.java](Client.java) asks for two numbers and an operator, sends them on port 5000, then displays the server reply.
- [Server.java](Server.java) accepts one client, calculates the expression, and returns the result.

The client uses `127.0.0.1`, which means the same computer. For two computers, use the server's LAN IP. This folder's current pair implements arithmetic. Trigonometric functions are a separate extension; Java `Math.sin/cos/tan` use radians (`radians = degrees × π / 180`).

## Run it

```bash
javac Server.java Client.java
```

Start `java Server` in one terminal, then `java Client` in another. Enter values such as `12`, `+`, and `3`. Expected reply: `Result: 15.0`.

## What to remember

- Request format is `number operator number`, with spaces.
- The client and server use newline-terminated text so `readLine()` knows when a message ends.
- `PrintWriter(..., true)` auto-flushes after `println()`.
- Invalid operators and division by zero should return errors.
- TCP gives an ordered byte stream, not built-in message boundaries.

## What to write in your manual

Draw the client/server message flow. Record the request, operator, result, port, and one invalid case such as division by zero. Explain which side reads input, calculates, and displays the answer.

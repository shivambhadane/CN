# 06 — One-Bit / Stop-and-Wait ARQ

## Main idea

ARQ (Automatic Repeat reQuest) makes delivery reliable using acknowledgements and retransmission. Stop-and-Wait sends one frame, then waits for an ACK before sending the next. It provides both flow control (do not overwhelm the receiver) and error recovery (retry missing data).

## Sequence numbers, ACKs, and timeouts

Sequence numbers alternate `0` and `1`. The receiver remembers which one it expects. An ACK confirms successful receipt or tells the sender which sequence is expected next. A NAK can ask for a retry, but timeout-and-retry is also common.

```text
Sender                         Receiver
DATA 0 ───────────────────────> accept once; expect 1
       <─────────────────────── ACK 1
DATA 1 ───────────────────────> accept once; expect 0
       <─────────────────────── ACK 0
```

- Lost frame: no ACK arrives; timeout; sender resends the same sequence.
- Lost ACK: sender resends an already accepted frame; receiver recognizes the duplicate, does not deliver it twice, and sends the ACK again.

## Sliding-window connection

Stop-and-Wait is the simplest sliding-window protocol: sender window = 1, receiver window = 1. A larger window lets multiple frames be sent before waiting, which improves use of long-delay links.

Ideal Stop-and-Wait utilization (ignoring errors and ACK time):

```text
U = 1 / (1 + 2a), where a = propagation time / frame transmission time
```

If propagation delay is large relative to frame transmission time, utilization is low because the sender spends more time waiting.

## Java simulation

[StopAndWait.java](StopAndWait.java) asks for a frame count and one frame/ACK loss to simulate. It prints retransmission and duplicate handling. It is a console simulation, not a real socket connection.

```bash
javac StopAndWait.java
java StopAndWait
```

Enter `0` for no loss or a frame number to simulate losing that frame or its ACK.

## What to write in your manual

Draw the data/ACK exchange. Show sequence values 0 and 1. Explain one lost-frame case and one lost-ACK case. For a lost ACK, show why the receiver must not deliver the duplicate twice.

## Compare the ARQ protocols

| Feature | Stop-and-Wait | Go-Back-N | Selective Repeat |
|---|---|---|---|
| Frames in flight | 1 | Multiple | Multiple |
| ACK style | Individual | Cumulative | Individual |
| Recovery after loss | Retry one frame | Retry missing and later outstanding frames | Retry only missing frame |
| Out-of-order buffering | No | No | Yes |

## Remember

- One-bit sequence numbers are enough because only one frame is outstanding.
- Timeout means resend the same sequence number.
- Duplicate detection prevents data from being delivered twice.
- Stop-and-Wait is simple but inefficient when propagation delay is high.

# 07 — Go-Back-N ARQ

## Main idea

Go-Back-N (GBN) is a sliding-window ARQ protocol. The sender can transmit several frames without waiting for each ACK. The receiver accepts only the next in-order frame. If a frame is missing, later out-of-order frames are discarded.

## Windows and acknowledgements

The sender keeps `base` (oldest unacknowledged frame) and `next` (next frame to send). A cumulative ACK says which frame the receiver expects next; it confirms all earlier frames arrived in order.

```text
Sender sends 0, 1, 2, 3
Frame 1 is lost
Receiver accepts 0; discards 2 and 3; repeats ACK for 1
Timeout → sender resends 1, 2, 3
```

If an ACK is lost, the sender may timeout and retry outstanding frames. The receiver discards duplicates and sends its cumulative ACK again.

## Sequence-number rule and utilization

With `k` sequence-number bits, there are `2^k` sequence values. GBN sender window must satisfy:

```text
W ≤ 2^k − 1
```

Idealized utilization: `U ≈ min(1, W/(1+2a))`, where `a` is propagation time divided by frame transmission time.

## Java simulation

[GoBackN.java](GoBackN.java) prints windows and simulates one lost frame. It shows that the receiver discards later frames and the sender retries from the missing frame through the end of its window. It is a console simulation.

```bash
javac GoBackN.java
java GoBackN
```

Enter total frames, window size, and a lost frame number (0 means no loss).

## What to write in your manual

Draw a sender window of at least four frames. Mark one middle frame as lost, show that later frames are discarded, and show the retransmission range. Explain what a cumulative ACK means.

## Remember

- Receiver window = 1; it does not buffer out-of-order frames.
- ACKs are cumulative.
- On timeout, retransmit the missing frame and later unacknowledged frames in that window.
- GBN is simpler than Selective Repeat, but may resend frames that had already reached the receiver.

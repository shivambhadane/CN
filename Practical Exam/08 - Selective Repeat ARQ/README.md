# 08 — Selective Repeat ARQ

## Main idea

Selective Repeat (SR) is a sliding-window protocol that ACKs frames individually. The receiver can buffer good frames that arrive out of order. If one frame is lost, only that frame is retransmitted.

```text
Sender sends 0, 1, 2, 3; frame 1 is lost
Receiver accepts 0, buffers 2 and 3, and ACKs them
Sender times out and retransmits only frame 1
Receiver now delivers 1, 2, 3 in order
```

If an ACK is lost, the sender retries that frame. The receiver recognizes the duplicate, avoids delivering it twice, and ACKs it again.

## Window-size rule

With `k` sequence bits, there are `2^k` values. To avoid confusing an old frame with a new frame after sequence numbers wrap around:

```text
W ≤ 2^(k−1)
```

For 3 sequence bits there are 8 values (0–7), so the maximum window size is 4.

## Java simulation

[SelectiveRepeat.java](SelectiveRepeat.java) simulates a window and one lost frame. It shows later frames being buffered and only the missing frame being resent. It is a console simulation.

```bash
javac SelectiveRepeat.java
java SelectiveRepeat
```

Enter total frames, window size, and one lost frame number (0 means no loss).

## What to write in your manual

Show the sender's frame/ACK status, mark one lost frame, show the receiver buffering later frames, and show that only the missing frame is retransmitted. State that buffered data is delivered upward in order after the gap is filled.

## Remember

- Receiver window is larger than 1 and can buffer out-of-order frames.
- Every frame has its own ACK/timer state.
- SR uses more memory and logic than GBN but avoids unnecessary retransmissions.
- GBN discards out-of-order frames and resends a run; SR buffers and resends selectively.

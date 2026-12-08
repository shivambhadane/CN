# 04 — Hamming Code

## Main idea

Hamming code adds parity bits to data. The receiver checks the parity groups to find the position of a single changed bit, flips that bit, and extracts the data again.

## Parity positions and formula

Put parity bits at positions that are powers of two: `1, 2, 4, 8, ...`. Put data in the remaining positions. For `m` data bits, choose the smallest number of parity bits `r` satisfying:

```text
2^r >= m + r + 1
total codeword bits n = m + r
```

Each parity bit checks positions whose binary index contains its position value. P1 checks positions with the 1s bit set; P2 checks the 2s bit; P4 checks the 4s bit; P8 checks the 8s bit. Use even parity in the programs here. XOR gives the parity bit because XOR is 1 when the group has an odd number of 1s.

## Encoding example: data `1011`

There are 4 data bits. `r=2` is too small because `4 < 4+2+1`; `r=3` works because `8 = 4+3+1`. Put data at positions 3, 5, 6, 7:

| Position | 1 | 2 | 3 | 4 | 5 | 6 | 7 |
|---|---:|---:|---:|---:|---:|---:|---:|
| Bit | P1 | P2 | 1 | P4 | 0 | 1 | 1 |

- P1 checks 1,3,5,7: `1 XOR 0 XOR 1 = 0` → P1=0.
- P2 checks 2,3,6,7: `1 XOR 1 XOR 1 = 1` → P2=1.
- P4 checks 4,5,6,7: `0 XOR 1 XOR 1 = 0` → P4=0.

The codeword is **`0110011`**.

## Receiver and syndrome example

Flip position 6: `0110011` becomes `0110001`. Recheck the groups:

| Check | Result | Meaning |
|---|---:|---|
| P1 | 0 | Pass |
| P2 | 1 | Failed; add 2 |
| P4 | 1 | Failed; add 4 |

Syndrome = `2+4=6`, or binary `110`. Flip position 6 to get `0110011`; remove parity positions 1, 2, and 4 to recover `1011`. Syndrome 0 means no error was detected. A nonzero syndrome points to a single error only under the assumption that at most one bit changed.

## Hamming code limits

- Hamming (7,4) uses 4 data bits and 3 parity bits; it corrects one bit.
- Extended Hamming (8,4) adds an overall parity bit; it can correct one bit and detect two (SECDED).
- Ordinary Hamming code does not reliably correct two changed bits; it may point to the wrong bit.
- Hamming corrects a single bit; CRC is mainly used to detect errors.

## Use the simple sender/receiver programs

- [HammingSender.java](HammingSender.java) reads 1–8 data bits, encodes them, lets you choose a bit to corrupt, and saves the sent bits to `hamming-code.txt`.
- [HammingReceiver.java](HammingReceiver.java) reads that file, calculates the syndrome, corrects one bit, and prints the recovered data.

```bash
javac HammingSender.java HammingReceiver.java
java HammingSender
java HammingReceiver
```

Try `1011`, then choose error position `6`. In the receiver, press Enter to use `hamming-code.txt`. Choose `0` in the sender for no error. Positions in the program are numbered from 1 at the left; array element 0 is unused.

## What to do and write in your manual

Write the parity-bit formula, show the position table and P1/P2/P4 calculations for `1011`, then show how flipping bit 6 gives syndrome 6 and recovery. Record the sender/receiver output and state the single-bit correction limit.

## Common mistakes

- Mixing odd and even parity.
- Forgetting that positions start from 1 in the codeword.
- Not including the parity bit when checking receiver parity.
- Flipping `syndrome - 1` instead of the bit at position `syndrome` in these Java programs.
- Assuming that ordinary Hamming code can safely correct two errors.

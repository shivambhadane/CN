# 05 — CRC Error Detection

## Main idea

CRC (Cyclic Redundancy Check) adds check bits to data so the receiver can detect many transmission errors. The sender divides the data by an agreed generator using XOR. It sends the data plus the division remainder. The receiver divides the whole codeword by the same generator.

```text
Sender: data + zeros → XOR division → remainder → send data + remainder
Receiver: received codeword → divide by same generator → zero remainder?
```

CRC detects errors; it does not normally identify the bad bit or correct it.

## Modulo-2 division

Modulo-2 subtraction is XOR: `0 XOR 0=0`, `0 XOR 1=1`, `1 XOR 0=1`, `1 XOR 1=0`. There are no carries or borrows. At each step, align the generator under the leftmost 1 and XOR. Skip leading 0s. The remaining final bits are the remainder.

A generator such as `1011` represents `x³ + x + 1`. Its degree is 3, so CRC has 3 bits.

## Worked example

Data = `1101`; generator = `1011`; generator degree = `4−1=3`.

Append three zeros, then divide:

```text
1101000 XOR 1011000 = 0110000
0110000 XOR 0101100 = 0011100
0011100 XOR 0010110 = 0001010
0001010 XOR 0001011 = 0000001
```

The final 3 bits are remainder `001`. Append them to the original data:

```text
Data:       1101
CRC:         001
Codeword:   1101001
```

Dividing `1101001` by `1011` gives `000`, so the receiver detects no error. If bit 5 flips, the received word `1101101` gives remainder `100`; the receiver reports an error.

## What the Java program does

[CRC.java](CRC.java) reads the data and generator, calculates the CRC and codeword, lets you flip one bit, and checks the received remainder.

```bash
javac CRC.java
java CRC
```

Enter `1101`, generator `1011`, and error position `5` to reproduce the example. Enter `0` for no error. Bit positions count from 1 at the leftmost bit.

## What to do and write in your manual

Show the generator degree, number of zeros appended, XOR division rows, remainder, and final codeword. Then demonstrate either zero remainder for the clean codeword or a nonzero remainder after corruption. Write the rule: zero means “no error detected,” not “guaranteed error-free.”

## Remember

- `r = generator length − 1`; append `r` zeros before division.
- CRC bits are the final `r` bits of the modulo-2 remainder.
- Send `data || CRC`; the receiver divides the entire codeword.
- Nonzero remainder means error detected. Zero remainder cannot detect every possible error pattern.
- CRC is not encryption or a cryptographic hash.
- CRC detects errors; Hamming code can correct a single-bit error.

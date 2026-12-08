# Experiment 1 — Digital Line Encoding

## Experiment title

**Implementation of Digital Line Encoding Techniques using Java**

This practical demonstrates six ways to represent binary data as signal levels or transitions:

1. Unipolar NRZ
2. Polar NRZ-L
3. NRZ Inverted (NRZ-I)
4. Bipolar Encoding (AMI)
5. Manchester Encoding
6. Differential Manchester Encoding

## Aim

To implement digital line encoding techniques and understand how binary data is changed into signals for transmission through a communication medium.

> **Code version note:** The separate [CN-Practical line-encoding guide](../CN-Practical/2-standalone-programs/01-line-encoding/README.md) describes an extended program with Polar RZ and some different signal conventions. The `LineEncoding.java` in this practical folder implements the six schemes listed above. For the exam, follow the rules and output of the local Java file linked below.

## 1. What is line encoding?

Line encoding converts digital data (`0` and `1`) into digital signals that can travel through a cable or another communication medium. The receiver observes the signal and decodes it back into bits.

```text
Binary data → Encoding rule → Signal levels/transitions → Communication medium
```

For example, the bit string `10110` can be represented by different signal patterns, depending on the encoding rule.

## 2. Basic terms

| Term | Meaning |
|---|---|
| Bit | The smallest unit of digital information: `0` or `1`. |
| Signal level | The voltage used to represent a bit, such as `+V`, `0`, or `-V`. |
| Bit duration (`Tb`) | The time used to send one bit. `Tb = 1 / bit rate`. |
| Transition | A change from one signal level to another. |
| Synchronization | Keeping sender and receiver timing aligned so bit boundaries can be identified. |

Some encodings use the signal's level to represent data. Others use transitions. Regular transitions help the receiver keep time.

## 3. Encoding methods

### 3.1 Unipolar NRZ

Unipolar NRZ uses positive voltage and zero voltage. The signal stays at its level for the full bit; it does not return to zero between bits.

| Bit | Signal |
|---|---|
| `0` | `0` |
| `1` | `+V` |

**Example:** `10110` → `+V, 0, +V, +V, 0`

**Advantages:** simple and easy to implement; uses only one voltage polarity.

**Disadvantages:** can have a DC component; long runs of zeros have no transitions, which can make synchronization difficult.

### 3.2 Polar NRZ-L

Polar NRZ-L uses positive and negative voltage. The signal level itself represents the bit. This practical uses the following convention:

| Bit | Signal |
|---|---|
| `0` | `+V` |
| `1` | `-V` |

**Example:** `10110` → `-V, +V, -V, -V, +V`

**Advantages:** simple; uses both voltage polarities.

**Disadvantages:** long runs of the same bit have no transitions; the receiver must distinguish positive from negative voltage.

> NRZ-L represents data with the signal level, not by checking whether the signal changed.

### 3.3 NRZ-I

NRZ-I is a differential encoding method: the data is represented by whether the signal changes. This practical starts at `-V` and uses these rules:

- Bit `1`: change the level at the start of the bit.
- Bit `0`: keep the previous level.

| Bit | Action | Example level after bit |
|---|---|---|
| `1` | Transition | `-V` changes to `+V` |
| `0` | No transition | Level stays the same |

For `10110`, starting at `-V`, the levels are `+V, +V, -V, +V, +V`.

**Advantages:** information is carried by transitions; less affected by reversing the signal wires than level-based NRZ-L.

**Disadvantages:** a long run of zeros has no transitions; sender and receiver must agree on the initial level.

> NRZ-L uses the level. NRZ-I uses a level change for a `1`.

### 3.4 Bipolar AMI

AMI means **Alternate Mark Inversion**. It uses three levels. A zero bit is always zero voltage; each one bit alternates between positive and negative voltage.

| Input | Signal |
|---|---|
| `0` | `0` |
| First `1` | `+V` |
| Second `1` | `-V` |
| Third `1` | `+V` |
| Fourth `1` | `-V` |

**Example:** `10110` → `+V, 0, -V, +V, 0`

**Advantages:** alternating marks can reduce a steady DC component; polarity violations can help reveal some errors.

**Disadvantages:** long runs of zeros have no transitions; it uses three signal levels.

### 3.5 Manchester encoding

Manchester divides every bit into two equal halves. There is always a transition in the middle, and the transition direction represents the bit. This practical uses the IEEE 802.3 convention:

| Bit | First half | Second half | Middle transition |
|---|---|---|---|
| `0` | LOW | HIGH | LOW to HIGH |
| `1` | HIGH | LOW | HIGH to LOW |

**Example:** `10110` → `HIGH-LOW | LOW-HIGH | HIGH-LOW | HIGH-LOW | LOW-HIGH`

**Advantages:** every bit has a middle transition, which helps the receiver recover timing; there are no long runs without a transition.

**Disadvantages:** needs more bandwidth and has more transitions than basic NRZ.

> The key point: Manchester always changes level in the middle of each bit.

### 3.6 Differential Manchester encoding

Differential Manchester also has a transition in the middle of every bit. The beginning of the bit carries the data. This practical starts at HIGH and uses these rules:

- Bit `0`: transition at the beginning.
- Bit `1`: no transition at the beginning.
- Every bit: transition in the middle.

**Example:** `10110` → `HIGH-LOW | HIGH-LOW | LOW-HIGH | HIGH-LOW | HIGH-LOW`

**Advantages:** the middle transition supports synchronization; data depends on transitions rather than an absolute voltage level.

**Disadvantages:** uses more bandwidth than NRZ and takes more steps to encode and decode.

| Manchester | Differential Manchester |
|---|---|
| Data is shown by the direction of the middle transition. | Data is shown by a transition or no transition at the beginning. |
| Every bit has a middle transition. | Every bit has a middle transition. |

## 4. Quick comparison

| Technique | Signal levels | Rule for representing data |
|---|---|---|
| Unipolar NRZ | `0`, `+V` | `1 = +V`, `0 = 0` |
| Polar NRZ-L | `+V`, `-V` | Bit is represented by the voltage level. In this practical, `0 = +V`, `1 = -V`. |
| NRZ-I | `+V`, `-V` | `1 = transition`, `0 = no transition` |
| Bipolar AMI | `+V`, `0`, `-V` | `0 = 0`; each `1` alternates polarity. |
| Manchester | `+V`, `-V` | Direction of the middle transition represents the bit. |
| Differential Manchester | `+V`, `-V` | Beginning transition represents the bit; middle transition is always present. |

## 5. General algorithm

1. Read a binary string from the user.
2. Check that it contains only `0` and `1`.
3. Apply each encoding rule to every bit.
4. Store the signal level or half-bit levels.
5. Display the encoded signals or draw their waveforms.

### Pseudocode

```text
START
READ binary data
IF data is empty or contains characters other than 0 and 1
    DISPLAY invalid input
    STOP
END IF

FOR each encoding method
    FOR each input bit
        apply that method's signal rule
    END FOR
    display the encoded signal
END FOR
STOP
```

## 6. Java program used in this folder

The source file is [LineEncoding.java](LineEncoding.java). It reads and validates binary input, creates a signal array for each method, and draws a text waveform with `+V`, `0`, and `-V` rows.

The program stores levels as integers:

| Integer | Signal level |
|---:|---|
| `1` | `+V` / HIGH |
| `0` | zero voltage |
| `-1` | `-V` / LOW |

Each input bit uses two array entries so the program can draw the two halves of a bit. Manchester methods can therefore show their middle transition. The NRZ and AMI methods store the same level in both halves.

### Main encoding logic

```text
Unipolar NRZ:          1 → +V; 0 → 0
Polar NRZ-L:           1 → -V; 0 → +V
NRZ-I:                 if bit is 1, toggle level; otherwise keep it
Bipolar AMI:           0 → 0; for every 1, toggle between +V and -V
Manchester:            0 → LOW-HIGH; 1 → HIGH-LOW
Differential Manchester: 0 → toggle at start; always toggle in the middle
```

## 7. Sample encoded values

For input `10110`, the signal values produced by the six rules are:

| Method | Encoded values |
|---|---|
| Unipolar NRZ | `+V, 0, +V, +V, 0` |
| Polar NRZ-L | `-V, +V, -V, -V, +V` |
| NRZ-I (initial `-V`) | `+V, +V, -V, +V, +V` |
| Bipolar AMI | `+V, 0, -V, +V, 0` |
| Manchester | `HIGH-LOW, LOW-HIGH, HIGH-LOW, HIGH-LOW, LOW-HIGH` |
| Differential Manchester (initial HIGH) | `HIGH-LOW, HIGH-LOW, LOW-HIGH, HIGH-LOW, HIGH-LOW` |

These are the encoded signal values. The Java program displays them as ASCII waveforms rather than printing this table directly.

## 8. Dry runs

### NRZ-I for `10110`

Initial level: `-V`. A `1` toggles the level; a `0` keeps it.

| Step | Bit | Operation | Output level |
|---:|---:|---|---|
| 1 | 1 | `-V` to `+V` | `+V` |
| 2 | 0 | No change | `+V` |
| 3 | 1 | `+V` to `-V` | `-V` |
| 4 | 1 | `-V` to `+V` | `+V` |
| 5 | 0 | No change | `+V` |

### Manchester for `10110`

| Bit | First half | Second half |
|---:|---|---|
| 1 | HIGH | LOW |
| 0 | LOW | HIGH |
| 1 | HIGH | LOW |
| 1 | HIGH | LOW |
| 0 | LOW | HIGH |

### Differential Manchester for `10110`

Initial level: HIGH. A `0` causes a beginning transition; every bit has a middle transition.

| Bit | Beginning transition? | First half | Middle transition? | Second half |
|---:|---|---|---|---|
| 1 | No | HIGH | Yes | LOW |
| 0 | Yes | HIGH | Yes | LOW |
| 1 | No | LOW | Yes | HIGH |
| 1 | No | HIGH | Yes | LOW |
| 0 | Yes | HIGH | Yes | LOW |

## 9. Practical procedure

1. Open `LineEncoding.java` in a Java editor or terminal.
2. Compile and run the program.
3. Enter a string containing only `0` and `1`, such as `10110`.
4. Observe the waveform printed for each encoding technique.
5. Compare the levels and transitions with the rules and dry runs above.
6. Try another input, such as `00011`, and observe how each encoding changes.

## 10. What to draw or write by hand

1. Write the input bit string and divide the time axis into equal bit intervals.
2. State the initial level and convention for NRZ-I, Manchester, and Differential Manchester.
3. Draw one waveform row for each encoding technique.
4. Show both half-bit levels for Manchester and Differential Manchester.
5. For AMI, alternate the polarity of each `1`; keep every `0` at zero voltage.
6. Write a short comparison of synchronization, transitions, and signal levels.

## 11. Important ideas for the exam

Line encoding is done at the **Physical Layer**. It maps bits to signal levels on a medium. Three common signal problems explain why different schemes are used:

| Problem | Simple meaning | Related encoding idea |
|---|---|---|
| Synchronization | The receiver can lose track of bit timing during a long flat signal. | Manchester methods add a middle transition to every bit. |
| DC component | The average voltage stays away from zero. Some transmission equipment does not pass a steady DC level well. | Unipolar NRZ can have DC; bipolar and transition-based codes can reduce it. |
| Baseline wandering | Long runs at one level shift the receiver's reference level and can cause bit errors. | Regular transitions help the receiver track the signal. |

**Self-clocking** means the signal has enough transitions for the receiver to recover timing from the data. Manchester and Differential Manchester are self-clocking because every bit has a middle transition. AMI can still have a long flat run for consecutive zeros; real systems use scrambling, such as B8ZS or HDB3, to handle long runs.

**Bit rate** is the number of data bits sent per second. **Baud rate** is the number of signal symbols sent per second. Manchester uses two half-bit signal intervals and may transition twice in one bit, so it is commonly taught as needing about twice the signaling rate of basic NRZ.

### What to demonstrate

The local program prints six waveforms. Try these inputs:

| Input | What it helps show |
|---|---|
| `10110` | A normal mixture of zeros and ones in all six methods. |
| `0000000` | NRZ and AMI can stay flat, while both Manchester methods still have a middle transition per bit. |
| `1111` | NRZ-I changes level for every one; NRZ-L keeps the same level for all four bits. |

Type the bits without spaces. No Wireshark capture is needed for this experiment: this program draws signals locally and does not send network packets.

## 12. Run the practical

Open a terminal in this folder and check that Java is available:

```text
java -version
javac -version
```

Compile and run:

```text
javac LineEncoding.java
java LineEncoding
```

Enter a bit string such as `10110`. The program rejects empty input and characters other than `0` and `1`. The public class and filename must both be named `LineEncoding` / `LineEncoding.java`.

## 13. Common errors

| Problem | What to check |
|---|---|
| `javac` is not recognized | A JDK may not be installed or added to PATH. Check with the lab assistant or use the installed JDK path. |
| `file not found: LineEncoding.java` | Move into the folder containing the file and check its name. On Windows, make sure it was not saved as `LineEncoding.java.txt`. |
| `Could not find or load main class` | Compile first, then run `java LineEncoding` from the same folder. |
| Invalid binary input | Enter only `0` and `1`, with no spaces. |
| Waveform differs from another textbook | Encoding conventions can differ. State the initial level and rule used by this program. |
| NRZ-I or Differential Manchester starts incorrectly | Check the initial level before processing the first bit. |

## 14. Viva questions

1. **What is line encoding?** Converting bits into signal levels or transitions for transmission.
2. **Which OSI layer uses line encoding?** The Physical Layer.
3. **What does NRZ mean?** Non-Return-to-Zero: the signal does not return to zero between every bit.
4. **What is the difference between NRZ-L and NRZ-I?** NRZ-L uses the level itself; NRZ-I uses a transition for a `1`.
5. **What is the AMI rule?** A `0` is zero voltage; each `1` alternates between positive and negative voltage.
6. **What is a DC component?** A non-zero average voltage in the signal.
7. **What does self-clocking mean?** The receiver can use signal transitions to keep its timing aligned with the sender.
8. **Why is Manchester self-clocking?** It always has a transition in the middle of every bit.
9. **How do Manchester and Differential Manchester represent data differently?** Manchester uses the direction of the middle transition; Differential Manchester uses a transition or no transition at the start.
10. **Why must the initial level be stated for NRZ-I?** Each bit depends on the previous signal level, including the level before the first bit.
11. **Can a long run of zeros cause a problem in AMI?** Yes. It produces a flat zero-voltage signal with few timing transitions.
12. **Does this practical need Wireshark?** No. The program generates waveforms locally and sends no packets.

## Last-minute revision

- **Unipolar:** `1 = +V`, `0 = 0`.
- **Polar NRZ-L:** data is the level; state the chosen `0`/`1` polarity.
- **NRZ-I:** `1` causes a transition; `0` keeps the level.
- **AMI:** `0 = 0`; successive `1`s alternate `+V`, `-V`.
- **Manchester:** always a middle transition; its direction represents the bit.
- **Differential Manchester:** always a middle transition; a beginning transition represents the bit.
- **Exam tip:** state the initial level and encoding convention before drawing a waveform.

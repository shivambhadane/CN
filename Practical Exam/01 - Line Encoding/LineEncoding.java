import java.util.Scanner; // Imports Scanner so the program can read input from the keyboard.

public class LineEncoding { // Defines the class; its name matches LineEncoding.java.
levels and input bits.
    static void drawWave(String title, int[] signal, String data) {

        int width = signal.length * 4 + 1; // Reserves four character columns for each signal half-bit.
        char[][] graph = new char[5][width]; // Creates a text drawing with five rows and the calculated width.

        for (int r = 0; r < 5; r++) { // Visits every row in the drawing.
            for (int c = 0; c < width; c++) { // Visits every column in the current row.
                graph[r][c] = ' '; // Fills each drawing position with a blank space.
            } // Ends the column loop.
        } // Ends the row loop.

        for (int i = 0; i < signal.length; i++) { // Processes every half-bit signal level.

            int row = signal[i] == 1 ? 0 // Maps +V to the top row.
                    : signal[i] == 0 ? 2 : 4; // Maps zero to the middle row and -V to the bottom row.

            int start = i * 4; // Finds the first drawing column for this half-bit.

            for (int x = start; x <= start + 4; x++) { // Moves across the columns used by this half-bit.
                graph[row][x] = '-'; // Draws a horizontal signal line at the correct voltage row.
            } // Ends the horizontal-line loop.

            if (i > 0 && signal[i] != signal[i - 1]) { // Draws a vertical edge when this level differs from the previous one.

    // Draws a waveform for one encoding method using the signal 
                int previousRow = signal[i - 1] == 1 ? 0 // Finds the drawing row of the previous level.
                        : signal[i - 1] == 0 ? 2 : 4; // Maps the previous zero or negative level to its row.

                for (int y = Math.min(previousRow, row); // Starts at the higher of the two row numbers.
                        y <= Math.max(previousRow, row); y++) { // Continues through the lower row number.
                    graph[y][start] = '|'; // Draws the vertical transition at this bit boundary.
                } // Ends the vertical-transition loop.
            } // Ends the transition check.
        } // Ends the signal-level loop.

        System.out.println("\n" + title); // Prints a blank line and the name of this encoding method.
        System.out.println(" +V |" + new String(graph[0])); // Prints the positive-voltage row of the waveform.
        System.out.println("  0 |" + new String(graph[2])); // Prints the zero-voltage row of the waveform.
        System.out.println(" -V |" + new String(graph[4])); // Prints the negative-voltage row of the waveform.

        System.out.print("    "); // Prints spacing so the input bits line up under the waveform.
        for (int i = 0; i < data.length(); i++) { // Visits each bit in the original input.
            System.out.print(data.charAt(i) + "    "); // Prints the bit under its signal interval.
        } // Ends the input-bit loop.
        System.out.println("\n"); // Moves to a new line and leaves a blank line before the next waveform.
    } // Ends the waveform drawing method.

    // Converts each input bit into two identical half-bit levels for Unipolar NRZ.
    static int[] unipolarNRZ(String data) {
        int[] s = new int[data.length() * 2]; // Creates two signal entries for every input bit.

        for (int i = 0; i < data.length(); i++) { // Processes each input bit in order.
            int level = data.charAt(i) == '1' ? 1 : 0; // Encodes 1 as +V and 0 as zero voltage.
            s[2 * i] = level; // Stores the level for the first half of the bit.
            s[2 * i + 1] = level; // Stores the same level for the second half of the bit.
        } // Ends the input-bit loop.
        return s; // Returns the completed signal array to the caller.
    } // Ends the Unipolar NRZ method.

    // Converts each input bit into two identical half-bit levels for Polar NRZ-L.
    static int[] polarNRZL(String data) {
        int[] s = new int[data.length() * 2]; // Creates two signal entries for every input bit.

        for (int i = 0; i < data.length(); i++) { // Processes each input bit in order.
            int level = data.charAt(i) == '1' ? -1 : 1; // Encodes 1 as -V and 0 as +V in this program.
            s[2 * i] = level; // Stores the level for the first half of the bit.
            s[2 * i + 1] = level; // Stores the same level for the second half of the bit.
        } // Ends the input-bit loop.
        return s; // Returns the completed signal array to the caller.
    } // Ends the Polar NRZ-L method.

    // Encodes a 1 as a level change and a 0 as no change (NRZ-I).
    static int[] nrzI(String data) {
        int[] s = new int[data.length() * 2]; // Creates two signal entries for every input bit.
        int level = -1; // Sets the initial signal level to -V.

        for (int i = 0; i < data.length(); i++) { // Processes each input bit in order.
            if (data.charAt(i) == '1') { // Checks whether the current bit is 1.
                level = -level; // Reverses the level to create a transition for a 1.
            } // For a 0, the level stays unchanged.

            s[2 * i] = level; // Stores the current level for the first half of the bit.
            s[2 * i + 1] = level; // Stores the same level for the second half of the bit.
        } // Ends the input-bit loop.
        return s; // Returns the completed signal array to the caller.
    } // Ends the NRZ-I method.

    // Encodes 0 as zero voltage and alternates the polarity of each 1 (AMI).
    static int[] bipolarAMI(String data) {
        int[] s = new int[data.length() * 2]; // Creates two signal entries for every input bit.
        int level = -1; // Starts with -V so that the first 1 changes to +V.

        for (int i = 0; i < data.length(); i++) { // Processes each input bit in order.
            if (data.charAt(i) == '1') { // Checks whether the current bit is 1.
                level = -level; // Changes polarity so consecutive 1s alternate between +V and -V.
            } else { // Runs when the current bit is 0.
                level = 0; // Encodes a 0 as zero voltage.
            } // Ends the bit-value choice.

            s[2 * i] = level; // Stores the level for the first half of the bit.
            s[2 * i + 1] = level; // Stores the same level for the second half of the bit.
        } // Ends the input-bit loop.
        return s; // Returns the completed signal array to the caller.
    } // Ends the Bipolar AMI method.

    // Encodes every bit as two opposite signal levels (Manchester encoding).
    static int[] manchester(String data) {
        int[] s = new int[data.length() * 2]; // Creates two signal entries for every input bit.

        for (int i = 0; i < data.length(); i++) { // Processes each input bit in order.
            if (data.charAt(i) == '0') { // Checks whether the current bit is 0.
                s[2 * i] = -1; // Makes the first half LOW for a 0.
                s[2 * i + 1] = 1; // Makes the second half HIGH, giving a LOW-to-HIGH middle transition.
            } else { // Runs when the current bit is 1.
                s[2 * i] = 1; // Makes the first half HIGH for a 1.
                s[2 * i + 1] = -1; // Makes the second half LOW, giving a HIGH-to-LOW middle transition.
            } // Ends the bit-value choice.
        } // Ends the input-bit loop.
        return s; // Returns the completed signal array to the caller.
    } // Ends the Manchester method.

    // Encodes data using a start transition for 0 and always a middle transition.
    static int[] differentialManchester(String data) {
        int[] s = new int[data.length() * 2]; // Creates two signal entries for every input bit.
        int level = 1; // Sets the initial signal level to HIGH.

        for (int i = 0; i < data.length(); i++) { // Processes each input bit in order.

            if (data.charAt(i) == '0') { // Checks whether the current bit is 0.
                level = -level; // Changes the level at the beginning of a 0 bit.
            } // For a 1, there is no beginning transition.

            s[2 * i] = level; // Stores the level for the first half of the bit.

            level = -level; // Reverses the level to make the required middle transition.

            s[2 * i + 1] = level; // Stores the level for the second half of the bit.
        } // Ends the input-bit loop.
        return s; // Returns the completed signal array to the caller.
    } // Ends the Differential Manchester method.

    // Starts the program and runs all six encoding methods.
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in); // Creates a Scanner to read from the keyboard.

        System.out.print("Enter binary data: "); // Asks the user to enter a binary string.
        String data = sc.nextLine().trim(); // Reads the input line and removes spaces at its ends.

        if (data.isEmpty() || !data.matches("[01]+")) { // Rejects empty input and characters other than 0 or 1.
            System.out.println("Invalid binary input!"); // Tells the user the input is not valid binary data.
            sc.close(); // Closes the Scanner because input will not be used again.
            return; // Stops main so the encoding methods do not run on invalid input.
        } // Ends the input-validation check.

        System.out.println("\n========== DIGITAL LINE ENCODING =========="); // Prints a heading before the results.

        drawWave("1. UNIPOLAR NRZ", // Gives the waveform a title.
                unipolarNRZ(data), data); // Encodes the input with Unipolar NRZ and draws its waveform.

        drawWave("2. POLAR NRZ-L", // Gives the waveform a title.
                polarNRZL(data), data); // Encodes the input with Polar NRZ-L and draws its waveform.

        drawWave("3. NRZ-I", // Gives the waveform a title.
                nrzI(data), data); // Encodes the input with NRZ-I and draws its waveform.

        drawWave("4. BIPOLAR AMI", // Gives the waveform a title.
                bipolarAMI(data), data); // Encodes the input with Bipolar AMI and draws its waveform.

        drawWave("5. MANCHESTER", // Gives the waveform a title.
                manchester(data), data); // Encodes the input with Manchester and draws its waveform.

        drawWave("6. DIFFERENTIAL MANCHESTER", // Gives the waveform a title.
                differentialManchester(data), data); // Encodes the input with Differential Manchester and draws it.

        sc.close(); // Closes the keyboard Scanner after all results have been printed.
    } // Ends the main method.
} // Ends the LineEncoding class.

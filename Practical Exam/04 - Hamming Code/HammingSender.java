import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

public class HammingSender {
    static boolean isParityPosition(int position) {
        return (position & (position - 1)) == 0;
    }

    static int[] encode(String data) {
        int m = data.length();
        int r = 0;
        while ((1 << r) < m + r + 1) r++;

        int n = m + r;
        int[] bits = new int[n + 1]; // position 0 is unused; positions 1..n match the paper.
        int dataIndex = 0;
        for (int position = 1; position <= n; position++) {
            if (!isParityPosition(position)) {
                bits[position] = data.charAt(dataIndex++) - '0';
            }
        }

        for (int p = 1; p <= n; p *= 2) {
            int parity = 0;
            for (int position = 1; position <= n; position++) {
                if (position != p && (position & p) != 0) parity ^= bits[position];
            }
            bits[p] = parity; // even parity
        }
        return bits;
    }

    static String toString(int[] bits) {
        StringBuilder result = new StringBuilder();
        for (int position = 1; position < bits.length; position++) result.append(bits[position]);
        return result.toString();
    }

    public static void main(String[] args) throws IOException {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter 7 or 8 data bits (or a shorter example such as 1011): ");
        String data = input.nextLine().trim();
        if (!data.matches("[01]{1,8}")) {
            System.out.println("Please enter 1 to 8 binary data bits.");
            return;
        }

        int[] bits = encode(data);
        String codeword = toString(bits);
        System.out.println("Hamming code: " + codeword);
        System.out.print("Bit position to corrupt (0 for no error, 1 for first bit): ");
        int errorPosition = Integer.parseInt(input.nextLine().trim());
        if (errorPosition < 0 || errorPosition >= bits.length) {
            System.out.println("Position must be from 0 to " + (bits.length - 1) + ".");
            return;
        }
        if (errorPosition > 0) bits[errorPosition] ^= 1;

        String transmitted = toString(bits);
        try (FileWriter file = new FileWriter("hamming-code.txt")) {
            file.write(transmitted);
        }
        System.out.println("Codeword written to hamming-code.txt: " + transmitted);
        System.out.println("Now run HammingReceiver to check and decode it.");
    }
}

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.Scanner;

public class HammingReceiver {
    static boolean isParityPosition(int position) {
        return (position & (position - 1)) == 0;
    }

    public static void main(String[] args) throws IOException {
        Scanner input = new Scanner(System.in);
        System.out.print("Codeword file [hamming-code.txt]: ");
        String fileName = input.nextLine().trim();
        if (fileName.isEmpty()) fileName = "hamming-code.txt";

        String codeword = new String(Files.readAllBytes(Paths.get(fileName))).trim();
        if (!codeword.matches("[01]+")) {
            System.out.println("The file must contain only 0 and 1.");
            return;
        }

        int n = codeword.length();
        int[] bits = new int[n + 1];
        for (int position = 1; position <= n; position++) {
            bits[position] = codeword.charAt(position - 1) - '0';
        }

        int syndrome = 0;
        for (int p = 1; p <= n; p *= 2) {
            int parityCheck = 0;
            for (int position = 1; position <= n; position++) {
                if ((position & p) != 0) parityCheck ^= bits[position];
            }
            if (parityCheck != 0) syndrome += p;
        }

        System.out.println("Received codeword: " + codeword);
        System.out.println("Syndrome (error position): " + syndrome);
        if (syndrome > 0 && syndrome <= n) {
            bits[syndrome] ^= 1;
            System.out.println("Corrected bit at position " + syndrome + ".");
        } else if (syndrome > n) {
            System.out.println("Syndrome is outside this codeword; cannot correct it.");
            return;
        } else {
            System.out.println("No single-bit error detected.");
        }

        StringBuilder recovered = new StringBuilder();
        for (int position = 1; position <= n; position++) {
            if (!isParityPosition(position)) recovered.append(bits[position]);
        }
        System.out.println("Corrected codeword: " + toString(bits));
        System.out.println("Recovered data bits: " + recovered);
        if (recovered.length() == 7 || recovered.length() == 8) {
            int value = Integer.parseInt(recovered.toString(), 2);
            System.out.println("Recovered decimal value: " + value);
            System.out.println("Recovered character: " + (char)value);
        }
    }

    static String toString(int[] bits) {
        StringBuilder result = new StringBuilder();
        for (int position = 1; position < bits.length; position++) result.append(bits[position]);
        return result.toString();
    }
}

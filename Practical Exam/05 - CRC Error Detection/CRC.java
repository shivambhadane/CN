import java.util.Scanner;

public class CRC {
    static String remainder(String value, String generator) {
        char[] bits = value.toCharArray();
        for (int i = 0; i <= bits.length - generator.length(); i++) {
            if (bits[i] == '1')
                for (int j = 0; j < generator.length(); j++)
                    bits[i + j] = bits[i + j] == generator.charAt(j) ? '0' : '1';
        }
        return new String(bits, bits.length - generator.length() + 1, generator.length() - 1);
    }
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.print("Data bits: "); String data = in.nextLine().trim();
        System.out.print("Generator bits: "); String g = in.nextLine().trim();
        if (!data.matches("[01]+") || !g.matches("1[01]+") || g.length() < 2 || g.charAt(g.length() - 1) != '1') {
            System.out.println("Use binary data and a generator of at least 2 bits that starts and ends with 1.");
            return;
        }
        StringBuilder padding = new StringBuilder();
        for (int i = 1; i < g.length(); i++) padding.append('0');
        String zeros = padding.toString();
        String crc = remainder(data + zeros, g);
        String sent = data + crc;
        System.out.println("CRC: " + crc);
        System.out.println("Codeword: " + sent);
        System.out.print("Position to corrupt (0 for none): ");
        int position = Integer.parseInt(in.nextLine().trim());
        if (position < 0 || position > sent.length()) {
            System.out.println("Position must be from 0 to " + sent.length() + ".");
            return;
        }
        char[] receivedBits = sent.toCharArray();
        if (position > 0) receivedBits[position - 1] = receivedBits[position - 1] == '0' ? '1' : '0';
        String received = new String(receivedBits);
        String check = remainder(received, g);
        System.out.println("Received bits: " + received);
        System.out.println("Receiver remainder: " + check);
        boolean hasError = check.indexOf('1') >= 0;
        System.out.println(hasError ? "Error detected" : "No error detected");
    }
}

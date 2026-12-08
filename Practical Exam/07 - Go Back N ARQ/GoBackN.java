import java.util.Scanner;

public class GoBackN {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.print("Frames to send: "); int total = in.nextInt();
        System.out.print("Window size: "); int window = in.nextInt();
        System.out.print("Frame to simulate as lost (0 for none): "); int lost = in.nextInt();
        int base = 1;
        while (base <= total) {
            int end = Math.min(total, base + window - 1);
            System.out.println("Send window " + base + ".." + end);
            if (lost >= base && lost <= end) {
                System.out.println("Frame " + lost + " lost; receiver discards later out-of-order frames");
                System.out.println("Timeout: resend " + lost + ".." + end);
                lost = 0;
            }
            base = end + 1;
            System.out.println("Cumulative ACK advances sender base to " + base);
        }
    }
}

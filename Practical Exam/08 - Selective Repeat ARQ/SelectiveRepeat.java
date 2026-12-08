import java.util.Scanner;

public class SelectiveRepeat {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.print("Number of frames: "); int n = in.nextInt();
        System.out.print("Window size: "); int w = in.nextInt();
        System.out.print("Frame to simulate as lost (0 for none): "); int lost = in.nextInt();
        for (int base = 1; base <= n; base += w) {
            int end = Math.min(n, base + w - 1);
            System.out.println("Send window " + base + ".." + end);
            for (int f = base; f <= end; f++) {
                if (f == lost) System.out.println("Frame " + f + " lost; buffer later frames and ACK them");
                else System.out.println("Frame " + f + " received and ACK " + f + " sent");
            }
            if (lost >= base && lost <= end) System.out.println("Timeout: retransmit only frame " + lost);
        }
    }
}

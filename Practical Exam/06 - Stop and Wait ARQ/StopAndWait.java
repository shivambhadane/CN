import java.util.Scanner;

public class StopAndWait {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.print("Number of frames: ");
        int total = in.nextInt();
        System.out.print("Frame number to lose (0 for none): ");
        int lostFrame = in.nextInt();
        System.out.print("ACK number to lose (0 for none): ");
        int lostAck = in.nextInt();

        int sequence = 0;
        int expected = 0;
        for (int frame = 1; frame <= total; frame++) {
            int attempt = 1;
            while (true) {
                System.out.println("Sender sends frame " + frame + " with sequence " + sequence);
                if (frame == lostFrame && attempt == 1) {
                    System.out.println("Frame lost. Timeout; resend the same sequence number.");
                    attempt++;
                    continue;
                }

                if (sequence == expected) {
                    System.out.println("Receiver accepts frame " + frame + " once.");
                    expected = 1 - expected;
                } else {
                    System.out.println("Receiver sees a duplicate; it does not deliver it again.");
                }
                int ack = expected;
                System.out.println("Receiver sends ACK " + ack);

                if (frame == lostAck && attempt == 1) {
                    System.out.println("ACK lost. Timeout; sender resends the same sequence number.");
                    attempt++;
                    continue;
                }

                System.out.println("Sender receives ACK " + ack + " and moves to the next frame.\n");
                sequence = 1 - sequence;
                break;
            }
        }
    }
}

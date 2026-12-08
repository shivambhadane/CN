
import java.net.*;
import java.util.*;

class DnsLookup {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        try {
            System.out.println("1. URL to IP");
            System.out.println("2. IP to URL");
            System.out.print("Enter choice: ");
            int ch = sc.nextInt();
            sc.nextLine();

            System.out.print("Enter URL or IP: ");
            String input = sc.nextLine();

            InetAddress ip = InetAddress.getByName(input);

            if (ch == 1) {
                System.out.println("IP Address: " + ip.getHostAddress());
            } else if (ch == 2) {
                System.out.println("URL: " + ip.getCanonicalHostName());
            } else {
                System.out.println("Invalid choice");
            }

        } catch (Exception e) {
            System.out.println("Unable to find host");
        }

        sc.close();
    }
}

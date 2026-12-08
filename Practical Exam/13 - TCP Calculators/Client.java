
import java.io.*;           // Provides text readers/writers and IOException.
import java.net.*;          // Provides the TCP Socket class.
import java.util.Scanner;  // Reads numbers and an operator typed by the user.

public class Client { // TCP arithmetic calculator client.

    public static void main(String[] args) { // Java starts the client here.
        try {
            // Create a TCP socket and connect to the calculator server on localhost, port 5000.
            // Replace 127.0.0.1 with the server's LAN IP when using two computers.
            Socket socket = new Socket("127.0.0.1", 5000);

            System.out.println("Connected to Arithmetic Server!"); // Confirm the connection succeeded.

            // Read text lines returned by the server.
            BufferedReader in = new BufferedReader(
                    new InputStreamReader(socket.getInputStream()) // Convert received bytes into characters.
            );

            // Send the calculation request as a text line; true enables auto-flush.
            PrintWriter out = new PrintWriter(
                    socket.getOutputStream(), true // Sends characters to the server over TCP.
            );

            // Create a keyboard reader for the user's numbers and operator.
            Scanner sc = new Scanner(System.in);

            System.out.print("Enter first number: "); // Prompt for the left operand.
            double num1 = sc.nextDouble();

            System.out.print("Enter operator (+, -, *, /, %): "); // Prompt for the operation.
            String operator = sc.next();

            System.out.print("Enter second number: "); // Prompt for the right operand.
            double num2 = sc.nextDouble();

            // Send one line with the agreed format: number, space, operator, space, number.
            out.println(num1 + " " + operator + " " + num2);

            // Wait for the server's newline-terminated answer or error message.
            String response = in.readLine();

            System.out.println("Server response: " + response); // Display the response from the server.

            socket.close(); // Close the TCP connection after the calculation.
            sc.close();     // Close the keyboard scanner.

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage()); // Report connection, input, or communication errors.
        }
    }
}

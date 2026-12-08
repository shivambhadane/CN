
import java.net.*; // Provides ServerSocket and Socket for TCP communication.
import java.io.*;  // Provides readers, writers, streams, and IOException.

public class Server { // TCP arithmetic calculator server.

    public static void main(String[] args) { // Java starts the server here.
        try {
            // Create a TCP server socket bound to port 5000; Java starts it listening.
            ServerSocket server = new ServerSocket(5000);
            System.out.println("Arithmetic Server waiting for client..."); // Show that the server is ready.

            // Wait until one client connects; this returns a connected socket.
            Socket socket = server.accept();
            System.out.println("Client connected!"); // Confirm the connection.

            // Read text lines that arrive from the connected client.
            BufferedReader in = new BufferedReader(
                    new InputStreamReader(socket.getInputStream()) // Convert received bytes into characters.
            );

            // Send text back to the client; true enables auto-flush after println().
            PrintWriter out = new PrintWriter(
                    socket.getOutputStream(), true // Sends bytes over the TCP connection.
            );

            // Read one request line, for example: 12.0 + 3.0.
            String data = in.readLine();

            // Split the request at spaces into first number, operator, and second number.
            String[] parts = data.split(" ");

            // Convert the first field from text to a number.
            double num1 = Double.parseDouble(parts[0]);
            // Save the arithmetic operator as text.
            String operator = parts[1];
            // Convert the third field from text to a number.
            double num2 = Double.parseDouble(parts[2]);

            // Initialize the answer; a valid operation will replace this value.
            double result = 0;

            // Choose the calculation that matches the operator sent by the client.
            switch (operator) {
                case "+":
                    result = num1 + num2; // Add the two numbers.
                    break;

                case "-":
                    result = num1 - num2; // Subtract the second number from the first.
                    break;

                case "*":
                    result = num1 * num2; // Multiply the numbers.
                    break;

                case "/":
                    // Division by zero is undefined, so return an error instead.
                    if (num2 == 0) {
                        out.println("Error: Division by zero"); // Send the error to the client.
                        break;
                    }
                    result = num1 / num2; // Divide the first number by the second.
                    break;

                case "%":
                    // Modulo by zero is also undefined.
                    if (num2 == 0) {
                        out.println("Error: Modulus by zero"); // Send the error to the client.
                        break;
                    }
                    result = num1 % num2; // Find the remainder after division.
                    break;

                default:
                    out.println("Invalid operator"); // Tell the client if the operator is unsupported.
                    break;
            }

            // Send a numeric result only when the operator was supported and its divisor was non-zero.
            if (operator.equals("+")
                    || operator.equals("-")
                    || operator.equals("*")
                    || (operator.equals("/") && num2 != 0)
                    || (operator.equals("%") && num2 != 0)) {

                out.println("Result: " + result); // Send the answer as a line to the client.
            }

            System.out.println("Calculation: " + data); // Print the received expression on the server.
            System.out.println("Result: " + result); // Print the computed value on the server.

            socket.close(); // Close this client's connected TCP socket.
            server.close(); // Stop listening for additional client connections.

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage()); // Report network, input, or parsing errors.
        }
    }
}

import java.io.*;
import java.net.*;

public class Client {
    public static void main(String[] args) throws Exception {
        Socket socket = new Socket("127.0.0.1", 8080);
        BufferedReader userInput = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter out = new PrintWriter(socket.getOutputStream(), true);
        BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));

        String text;
        while (true) {
            System.out.print("Enter a string (or 'exit' to quit): ");
            text = userInput.readLine();
            out.println(text);

            if (text.equalsIgnoreCase("exit")) {
                break;
            }

            String reversed = in.readLine();
            System.out.println("Reversed: " + reversed);
        }

        socket.close();
        System.out.println("Client closed.");
    }
}

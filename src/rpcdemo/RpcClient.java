package rpcdemo;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;

public class RpcClient {

    public static void main(String[] args) {
        String host = "127.0.0.1";
        int port = 9999;

        System.out.println("[Client] Program started.");
        System.out.println("[Client] About to connect to " + host + ":" + port);

        try (
                Socket socket = new Socket(host, port);
                PrintWriter writer = new PrintWriter(socket.getOutputStream(), true);
                BufferedReader reader = new BufferedReader(
                        new InputStreamReader(socket.getInputStream())
                )
        ) {
            System.out.println("[Client] Connected to server.");

            String request = "sayHello:Tom";
            System.out.println("[Client] About to send request: " + request);

            writer.println(request);

            System.out.println("[Client] Request sent. Waiting for response...");

            String response = reader.readLine();
            System.out.println("[Client] Received response: " + response);

        } catch (IOException e) {
            System.out.println("[Client] Exception happened!");
            e.printStackTrace();
        }

        System.out.println("[Client] Program finished.");
    }
}
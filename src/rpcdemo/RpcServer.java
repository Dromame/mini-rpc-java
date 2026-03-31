package rpcdemo;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;

public class RpcServer {

    public static void main(String[] args) {
        int port = 9999;
        HelloService helloService = new HelloService();

        try (ServerSocket serverSocket = new ServerSocket(port)) {
            System.out.println("RPC Server started on port " + port);

            while (true) {
                System.out.println("[Server] Waiting for client connection...");
                Socket socket = serverSocket.accept();
                System.out.println("[Server] Client connected: " + socket.getInetAddress());

                handleClient(socket, helloService);
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private static void handleClient(Socket socket, HelloService helloService) {
        try (
                BufferedReader reader = new BufferedReader(
                        new InputStreamReader(socket.getInputStream())
                );
                PrintWriter writer = new PrintWriter(socket.getOutputStream(), true)
        ) {
            System.out.println("[Server] Ready to read request...");
            String request = reader.readLine();
            System.out.println("[Server] Received request: " + request);

            String response = processRequest(request, helloService);
            System.out.println("[Server] Ready to send response: " + response);

            writer.println(response);
            System.out.println("[Server] Response sent.");

        } catch (IOException e) {
            e.printStackTrace();
        } finally {
            try {
                socket.close();
                System.out.println("[Server] Connection closed.");
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }

    private static String processRequest(String request, HelloService helloService) {
        if (request == null || request.isEmpty()) {
            return "ERROR: empty request";
        }

        if (request.startsWith("sayHello:")) {
            String name = request.substring("sayHello:".length());
            return helloService.sayHello(name);
        }

        return "ERROR: unknown request -> " + request;
    }
}
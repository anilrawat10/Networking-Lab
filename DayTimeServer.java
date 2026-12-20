import java.io.*;
import java.net.*;
import java.time.LocalDateTime;

public class DayTimeServer {
    public static void main(String[] args) {
        int port = 5000;
        try (ServerSocket serverSocket = new ServerSocket(port)) {
            System.out.println("Daytime Server listening on port " + port);
            while (true) {
                Socket clientSocket = serverSocket.accept();
                System.out.println("Client connected : " + clientSocket.getInetAddress());

                PrintWriter out = new PrintWriter(clientSocket.getOutputStream(), true);

                LocalDateTime now = LocalDateTime.now();
                String datetime = now.toString();

                out.println("Current date and time: " + datetime);
                clientSocket.close();
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
import java.io.*;
import java.net.*;
public class SocketOptionDemo {
    public static void main(String[] args) {
        
        try {
            ServerSocket serverSocket = new ServerSocket();
            serverSocket.setReuseAddress(true); // Allow the socket to be bound even if it was recently closed
            serverSocket.bind(new InetSocketAddress(8080));
            System.out.println("Server started on port 8080");
            System.out.println("SO_REUSEADDR ="+serverSocket.getReuseAddress());
            while (true) {
                // Accept connections or add logic here
                System.out.println("Waiting for a client connection...");
                Socket clientSocket = serverSocket.accept();
                System.out.println("Client connected: " + clientSocket.getInetAddress());
                clientSocket.setSoTimeout(5000); // Set a timeout of 5 seconds for read operations
                System.out.println("SO_TIMEOUT = " + clientSocket.getSoTimeout());
                clientSocket.setReceiveBufferSize(65536); //Set the receive buffer size to 1024 bytes
                System.out.println("SO_RCVBUF = " + clientSocket.getReceiveBufferSize());
                try{
                    BufferedReader in = new BufferedReader(new InputStreamReader(clientSocket.getInputStream()));
                    System.out.println("Waiting for client data (max 5 seconds)...");
                    String line = in.readLine();
                    System.out.println("Received : " + line);
                }catch (SocketTimeoutException e){
                    System.out.println("Read timed out ! (client silent for too long )");

                }
                clientSocket.close();
                System.out.println("Client diconnected.\n");
                }
            }catch (IOException e){
                e.printStackTrace();
            }
            }
        }
import java.io.*;
import java.net.*;
public class BinaryFileServer {
    public static void main(String[] args) {
        int port = 5000; //Server port
        String filepath = "C:\\Users\\anilr\\OneDrive\\Pictures\\Screenshots 1"; //Binary file to send
        try(ServerSocket serverSocket = new ServerSocket(port)){
            System.out.println("Server started. Waiting for clients...");
            while(true){
                try(Socket socket = serverSocket.accept();
                    FileInputStream fileInputStream = new FileInputStream(filepath);
                    OutputStream outputStream = socket.getOutputStream()){
                        System.out.println("Client connected: " + socket.getInetAddress());
                        //send data in chunks
                        byte[] buffer = new byte[4096];
                        int bytesRead;
                        while((bytesRead = fileInputStream.read(buffer)) != -1){
                            outputStream.write(buffer, 0, bytesRead);
                        }
                        outputStream.flush();
                        System.out.println("File sent successfully.");
                } catch(IOException e){
                    System.err.println("Error while sending file: " + e.getMessage());
                }}}catch(IOException e){
            System.err.println("Error starting server: " + e.getMessage());
                }}}
                
                        
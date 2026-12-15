import java.io.*;
import java.net.*;
public class BinaryFileClient {
    public static void main(String[] args) {
        String serverAddress = "localhost"; //Server address
        int port = 5000; //Server port
        String saveFilePath = "C:\\Users\\anilr\\OneDrive\\Pictures\\Screenshots 1\\received_file"; //Path to save received file
        try(Socket socket = new Socket(serverAddress, port);
            InputStream inputStream = socket.getInputStream();
            FileOutputStream fileOutputStream = new FileOutputStream(saveFilePath)){
                System.out.println("Connected to server. Receiving file...");
                //receive data in chunks
                byte[] buffer = new byte[4096];
                int bytesRead;
                while((bytesRead = inputStream.read(buffer)) != -1){
                    fileOutputStream.write(buffer, 0, bytesRead);
                }
                
                System.out.println("File received successfully." +saveFilePath);
        } catch(IOException e){
            System.err.println("Client error: " + e.getMessage());
        }
    }
}
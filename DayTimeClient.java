import java.io.*;
import java.net.*;
public class DayTimeClient {
    public static void main(String[] args){
        String hostname="localhost"; //Server address
        int port = 5000; //Port number of the server
        try (Socket socket = new Socket(hostname, port); //Client to the server
             BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()))) {
            // Read the response from the server
            String response = in.readLine();
            System.out.println("Server response: "+response);
        } catch(IOException e){
            e.printStackTrace();
        }
    }
}

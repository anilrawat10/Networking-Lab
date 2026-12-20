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

// Client Output:
// Server response: Current date and time: 2024-06-15T14:30:45.123456
// Note: The actual date and time will vary based on when the client connects to the server.
//Server Output:    
//Daytime Server listening on port 5000 client connected : /

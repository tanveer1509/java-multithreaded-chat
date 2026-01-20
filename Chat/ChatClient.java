package Chat;                                                                                                                                                                                                      
import java.io.*;                                                                                          
import java.net.*;                                                                                         
import java.util.Scanner;                                                                                  
                                                                                                           
public class ChatClient {                                                                                  
    private static final String SERVER_ADDRESS = "localhost";                                              
    private static final int SERVER_PORT = 12345;                                                          
                                                                                                           
    public static void main(String[] args) {                                                               
        try {                                                                                              
            // Connect to the server                                                                       
            Socket socket = new Socket(SERVER_ADDRESS, SERVER_PORT);                                       
            System.out.println("Connected to the chat server!");                                           
                                                                                                           
            // Thread to listen for incoming messages from server                                          
            IncomingReader reader = new IncomingReader(socket);                                            
            Thread readerThread = new Thread(reader);                                                      
            readerThread.start();                                                                          
                                                                                                           
            // Main thread handles user input sending to server                                            
            PrintWriter out = new PrintWriter(socket.getOutputStream(), true);                             
            Scanner scanner = new Scanner(System.in);                                                      
                                                                                                           
            while (true) {                                                                                 
                String input = scanner.nextLine();                                                         
                out.println(input);                                                                        
            }                                                                                              
                                                                                                           
        } catch (IOException e) {                                                                          
            System.out.println("Connection error: " + e.getMessage());                                     
        }                                                                                                  
    }                                                                                                      
                                                                                                           
    // Helper class to read messages from server in background                                             
    private static class IncomingReader implements Runnable {                                              
        private Socket socket;                                                                             
                                                                                                           
        public IncomingReader(Socket socket) {                                                             
            this.socket = socket;                                                                          
        }                                                                                                  
                                                                                                           
        public void run() {                                                                                
            try {                                                                                          
                BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));    
                String message;                                                                            
                // Loop to print any message received from server                                          
                while ((message = in.readLine()) != null) {                                                
                    System.out.println(message);                                                           
                }                                                                                          
            } catch (IOException e) {                                                                      
                System.out.println("Server connection closed.");                                           
            }                                                                                              
        }                                                                                                  
    }                                                                                                      
}     

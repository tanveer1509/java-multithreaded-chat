package Chat;                                                                                            
                                                                                                         
import java.io.*;                                                                                        
import java.net.*;                                                                                       
import java.util.*;                                                                                      
                                                                                                         
public class ChatServer {                                                                                
    // List to keep track of all connected clients                                                       
    private static Set<PrintWriter> clientWriters = new HashSet<>();                                     
    private static int userIdCounter = 1; // To give unique IDs                                          
    public static void main(String[] args) {                                                             
        System.out.println("Chat Server is running...");                                                 
        try (ServerSocket serverSocket = new ServerSocket(12345)) {                                      
            while (true) {                                                                               
                // Wait for a client to connect                                                          
                Socket socket = serverSocket.accept();                                                   
                System.out.println("New user connected!");                                               
                                                                                                         
                // Create a new handler for this user and start it                                       
                ClientHandler handler = new ClientHandler(socket);                                       
                handler.start();                                                                         
            }                                                                                            
        } catch (IOException e) {                                                                        
            e.printStackTrace();                                                                         
        }                                                                                                
    }                                                                                                    
                                                                                                         
    // Helper class to handle each client in a separate thread                                           
    private static class ClientHandler extends Thread {                                                  
        private Socket socket;                                                                           
        private PrintWriter out;                                                                         
        private int userID;                                                                              
                                                                                                         
        public ClientHandler(Socket socket) {                                                            
            this.socket = socket;                                                                        
            this.userID = userIdCounter++;                                                               
        }                                                                                                
                                                                                                         
        public void run() {                                                                              
            try {                                                                                        
                // Setup input and output streams                                                        
                InputStream input = socket.getInputStream();                                             
                BufferedReader in = new BufferedReader(new InputStreamReader(input));                    
                OutputStream output = socket.getOutputStream();                                          
                out = new PrintWriter(output, true);                                                     
                                                                                                         
                // Add this client's writer to the set                                                   
                synchronized (clientWriters) {                                                           
                    clientWriters.add(out);                                                              
                }                                                                                        
                                                                                                         
                // Let the user know they joined                                                         
                out.println("Welcome User " + userID + "! You are connected.");                          
                broadcast("User " + userID + " has joined the chat.");                                   
                                                                                                         
                String message;                                                                          
                // Keep reading messages from this client                                                
                while ((message = in.readLine()) != null) {                                              
                    System.out.println("Received: " + message);                                          
                    broadcast("User " + userID + ": " + message);                                        
                }                                                                                        
            } catch (IOException e) {                                                                    
                System.out.println("User " + userID + " disconnected.");                                 
            } finally {                                                                                  
                // Cleanup when user leaves                                                              
                if (out != null) {                                                                       
                    synchronized (clientWriters) {                                                       
                        clientWriters.remove(out);                                                       
                    }                                                                                    
                }                                                                                        
                try {                                                                                    
                    socket.close();                                                                      
                } catch (IOException e) {                                                                
                    e.printStackTrace();                                                                 
                }                                                                                        
                broadcast("User " + userID + " has left.");                                              
            }                                                                                            
        }                                                                                                
    }                                                                                                    
                                                                                                         
    // Send a message to ALL connected clients                                                           
    private static void broadcast(String message) {                                                      
        synchronized (clientWriters) {                                                                   
            for (PrintWriter writer : clientWriters) {                                                   
                writer.println(message);                                                                 
            }                                                                                            
        }                                                                                                
    }                                                                                                    
} 

# Multithreaded Chat Application

## Description
This is a text-based chat application using Java Sockets. It consists of a multi-threaded server that handles connections and broadcasts messages, and a client application that allows users to send and receive messages in real-time via the console.

## Files
* **ChatServer.java:** Handles client connections, assigns User IDs, and broadcasts messages.
* **ChatClient.java:** Connects to localhost, sends user input, and listens for incoming messages.

## How to Run
1. Compile both files in your Java IDE (Eclipse, IntelliJ, etc.) or via the command line.
2. Run `ChatServer.java` first. Wait for the "Chat Server is running..." message.
3. Run `ChatClient.java` to connect a user.
4. (Optional) Run `ChatClient.java` again to connect a second user for a group chat.
5. Type messages in the client console to chat.

## Design Choices
* **Threading:** Used a custom ClientHandler thread in the server to manage multiple users simultaneously without blocking.
* **I/O:** Used PrintWriter and BufferedReader for efficient text communication.

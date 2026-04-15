package com.example.socket;

import java.io.*;
import java.net.*;

/**
 * Socket Server Implementation
 */
public class Server {

    private static final int PORT = 5000;

    public static void main(String[] args) {
        try {
            startServer();
        } catch (IOException e) {
            System.err.println("Server error: " + e.getMessage());
            e.printStackTrace();
        }
    }

    /**
     * Start the socket server
     */
    public static void startServer() throws IOException {
        ServerSocket serverSocket = new ServerSocket(PORT);
        System.out.println("Server started on port " + PORT + "...");
        System.out.println("Waiting for client connection...");

        Socket socket = serverSocket.accept();
        System.out.println("Client connected!");

        BufferedReader in = new BufferedReader(
                new InputStreamReader(socket.getInputStream()));
        PrintWriter out = new PrintWriter(
                socket.getOutputStream(), true);

        String msg = in.readLine();
        System.out.println("Client says: " + msg);
        out.println("Server received: " + msg);

        socket.close();
        serverSocket.close();
        System.out.println("Server closed.");
    }
}
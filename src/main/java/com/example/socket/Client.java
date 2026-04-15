package com.example.socket;

import java.io.*;
import java.net.*;

/**
 * Socket Client Implementation
 */
public class Client {

    private static final String SERVER_HOST = "localhost";
    private static final int SERVER_PORT = 5000;

    public static void main(String[] args) {
        try {
            connectToServer();
        } catch (IOException e) {
            System.err.println("Client error: " + e.getMessage());
            e.printStackTrace();
        }
    }

    /**
     * Connect to socket server
     */
    public static void connectToServer() throws IOException {
        Socket socket = new Socket(SERVER_HOST, SERVER_PORT);
        System.out.println("Connected to server at " + SERVER_HOST + ":" + SERVER_PORT);

        BufferedReader in = new BufferedReader(
                new InputStreamReader(socket.getInputStream()));
        PrintWriter out = new PrintWriter(
                socket.getOutputStream(), true);

        out.println("Hello from client - " + System.currentTimeMillis());
        String response = in.readLine();
        System.out.println("Server response: " + response);

        socket.close();
        System.out.println("Client closed.");
    }
}
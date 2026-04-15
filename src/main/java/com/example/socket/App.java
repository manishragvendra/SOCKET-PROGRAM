package com.example.socket;

/**
 * Main Application Class
 */
public class App {

    /**
     * Greet method for testing
     */
    public static String greet(String name) {
        if (name == null || name.trim().isEmpty()) {
            return "Hello, Guest";
        }
        return "Hello, " + name;
    }

    /**
     * Add numbers method
     */
    public static int add(int a, int b) {
        return a + b;
    }

    /**
     * Main method
     */
    public static void main(String[] args) {
        System.out.println("=== Socket Console App ===");
        System.out.println(greet("Manish"));
        System.out.println("Sum of 5 and 3: " + add(5, 3));
        System.out.println("Application started successfully!");
    }
}
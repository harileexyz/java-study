package com.desing_patterns.singleton;

public class Main {
    public static void main(String[] args) {
        System.out.println("--- Starting Application ---");

        // Get the logger instance.
        Logger logger1 = Logger.getInstance();
        logger1.log("User logged in.");

        // Get the logger instance again from another part of the app.
        Logger logger2 = Logger.getInstance();
        logger2.log("Data was processed.");

        // --- Verification ---
        // Let's check if logger1 and logger2 are the same object.
        if (logger1 == logger2) {
            System.out.println("\nVerification: logger1 and logger2 are the exact same instance.");
            System.out.println("The Singleton pattern is working!");
        } else {
            System.out.println("\nError: Multiple logger instances were created.");
        }
    }
}

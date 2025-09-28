package com.desing_patterns.singleton;

public class Logger {

    private static Logger instance;
    private String logFile = "application.log";

    private Logger() {
        // This could contain setup logic, like opening the log file.
        System.out.println("Logger instance created. Logging to: " + logFile);
    }

    // 3. The public static method to get the single instance.
    public static Logger getInstance() {
        // If an instance doesn't exist yet, create one.
        if (instance == null) {
            instance = new Logger();
        }
        // Return the one and only instance.
        return instance;
    }

    // A regular method for the logger to use.
    public void log(String message) {
        System.out.println("[LOG]: " + message);
    }

}

package com.ecommerce.system;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.StringReader;

/**
 * Utility class that demonstrates the core Java exception-handling patterns.
 * Run this class directly from IntelliJ to showcase each scenario.
 */
public class ExceptionBasics {

    public static void main(String[] args) {
        basicTryCatch();
        multiCatchExample();
        nestedTryExample();
        finallyExample();
        throwVsThrowsExample();
        throwableCatchExample();
        finalKeywordExample();
        try {
            tryWithResourcesExample();
        } catch (IOException e) {
            System.err.println("Resource read failed: " + e.getMessage());
        }
        propagateExample();
    }

    private static void basicTryCatch() {
        System.out.println("\n--- Basic try/catch ---");
        try {
            int value = Integer.parseInt("42A");
            System.out.println("Parsed value: " + value);
        } catch (NumberFormatException ex) {
            System.err.println("Could not parse number: " + ex.getMessage());
        }
    }

    private static void multiCatchExample() {
        System.out.println("\n--- Multi-catch ---");
        String[] samples = {"100", null, "ten"};
        for (String sample : samples) {
            try {
                int value = Integer.parseInt(sample.trim());
                System.out.println("Parsed: " + value);
            } catch (NumberFormatException | NullPointerException ex) {
                System.err.println("Problem parsing '" + sample + "': " + ex.getClass().getSimpleName());
            }
        }
    }

    private static void nestedTryExample() {
        System.out.println("\n--- Nested try ---");
        String[] inventory = {"5", "-1", "two"};
        for (String entry : inventory) {
            try {
                try {
                    int quantity = Integer.parseInt(entry);
                    if (quantity < 0) {
                        throw new IllegalArgumentException("Quantity cannot be negative: " + quantity);
                    }
                    System.out.println("Good inventory record: " + quantity);
                } catch (NumberFormatException inner) {
                    System.err.println("Inner catch: not a number -> " + inner.getMessage());
                    throw new IllegalArgumentException("Inventory data corrupt", inner);
                }
            } catch (IllegalArgumentException outer) {
                System.err.println("Outer catch saw issue: " + outer.getMessage());
            }
        }
    }

    private static void finallyExample() {
        System.out.println("\n--- Finally always runs ---");
        System.out.println("Result: " + computeGrade(-10));
    }

    private static String computeGrade(int score) {
        try {
            if (score < 0) {
                throw new IllegalArgumentException("Score cannot be negative");
            }
            return score >= 50 ? "PASS" : "FAIL";
        } catch (IllegalArgumentException ex) {
            return "Invalid score";
        } finally {
            System.out.println("computeGrade() finished checking score");
        }
    }

    private static void throwVsThrowsExample() {
        System.out.println("\n--- throw vs throws ---");
        try {
            validateStock(-3);
        } catch (IllegalArgumentException ex) {
            System.err.println("Caught from validateStock: " + ex.getMessage());
        }
    }

    private static void validateStock(int quantity) throws IllegalArgumentException {
        if (quantity < 0) {
            throw new IllegalArgumentException("Negative stock level: " + quantity);
        }
        System.out.println("Stock is valid: " + quantity);
    }

    private static void throwableCatchExample() {
        System.out.println("\n--- Catching Throwable (not common) ---");
        try {
            throw new RuntimeException("Unexpected runtime issue");
        } catch (Throwable throwable) {
            System.err.println("Caught at top-level: " + throwable.getClass().getSimpleName());
        }
    }

    private static void finalKeywordExample() {
        System.out.println("\n--- final vs finally vs finalize ---");
        final int maxRetries = 3;
        System.out.println("final variable maxRetries = " + maxRetries);
        // maxRetries = 5; // Uncommenting this line shows IntelliJ error: cannot assign a value to final variable
        System.out.println("finally is demonstrated in computeGrade(); finalize() is a legacy Object method, rarely used.");
    }

    private static void tryWithResourcesExample() throws IOException {
        System.out.println("\n--- Try-with-resources ---");
        String data = "timeout=30\nretry=abc\n";
        try (BufferedReader reader = new BufferedReader(new StringReader(data))) {
            String line;
            while ((line = reader.readLine()) != null) {
                if (line.startsWith("retry")) {
                    throw new IOException("Retry value is not numeric");
                }
                System.out.println("Read config: " + line);
            }
        }
    }

    private static void propagateExample() {
        System.out.println("\n--- Propagating with throws ---");
        try {
            readConfig();
        } catch (IOException ex) {
            System.err.println("Caller handled IOException: " + ex.getMessage());
        }
    }

    private static void readConfig() throws IOException {
        throw new IOException("Configuration file missing");
    }
}

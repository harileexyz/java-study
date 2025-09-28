package com.ecommerce.system;

public class Main {
    public static void main(String[] args) {
        OrderProcessor processor = new OrderProcessor();

        try {
            processor.processOrder("LAPTOP-001", 2);
        } catch (OutOfStockException e) {
            System.err.println("Error: " + e.getMessage());
        }

        try {
            processor.processOrder("LAPTOP-001", 10);
        } catch (OutOfStockException e) {
            System.err.println("Order failed to place! Reason: " + e.getMessage());
        }

        try {
            processor.processOrder(null, 1);
        } catch (NullPointerException e) {
            System.err.println("System Error: A null item code was processed. " + e.getMessage());
        } catch (OutOfStockException e) {
            System.err.println("Error: " + e.getMessage());
        }
    }
}

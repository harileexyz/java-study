package com.ecommerce.system;

public class OutOfStockException extends Exception {
    public OutOfStockException(String message) {
        super(message);
    }
}

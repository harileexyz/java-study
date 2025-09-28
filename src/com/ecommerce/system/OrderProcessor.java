package com.ecommerce.system;

public class OrderProcessor {

    public void processOrder(String itemCode, int quantity) throws OutOfStockException {
        System.out.println("\n--- Processing order for item: " + itemCode + ", quantity: " + quantity + " ---");

        try {
            if (itemCode == null) {
                throw new NullPointerException("Item code cannot be null.");
            }

            int stock = checkStockLevel(itemCode);
            if (quantity > stock) {
                throw new OutOfStockException("Cannot process order. Only " + stock + " items left in stock.");
            }

            if (quantity <= 0) {
                throw new IllegalArgumentException("Order quantity must be positive.");
            }

            System.out.println("Order successful! " + quantity + " of " + itemCode + " will be shipped.");
        } finally {
            System.out.println("...Finished order processing attempt.");
        }
    }

    private int checkStockLevel(String itemCode) {
        if (itemCode.equalsIgnoreCase("LAPTOP-001")) {
            return 5;
        }
        return 0;
    }
}

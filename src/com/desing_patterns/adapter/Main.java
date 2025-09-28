package com.desing_patterns.adapter;

// --- Main class to demonstrate ---
public class Main {
    public static void main(String[] args) {
        Sparrow sparrow = new Sparrow();
        ToyDuck plasticDuck = new ToyDuck();

        // Create an adapter to make the duck behave like a bird
        Bird duckAdapter = new BirdAdapter(plasticDuck);

        System.out.println("--- Testing the real bird ---");
        sparrow.fly();
        sparrow.makeSound();

        System.out.println("\n--- Testing the toy duck through the adapter ---");
        // We can now treat the adapted duck just like any other bird.
        duckAdapter.fly();
        duckAdapter.makeSound(); // This will call squeak() internally!
    }
}
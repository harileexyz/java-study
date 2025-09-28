package com.desing_patterns.adapter;

// --- The ADAPTER Class ---
// This class makes a ToyDuck look and behave like a Bird.
class BirdAdapter implements Bird {
    // The adapter holds a reference to the object it needs to adapt.
    private ToyDuck toyDuck;

    public BirdAdapter(ToyDuck toyDuck) {
        this.toyDuck = toyDuck;
    }

    // --- Translation Logic ---
    @Override
    public void fly() {
        // A toy duck can't fly, so we provide a sensible implementation.
        System.out.println("A toy duck can't fly.");
    }

    @Override
    public void makeSound() {
        // Here's the key translation: The 'makeSound' call is
        // translated into a 'squeak' call on the toy duck.
        toyDuck.squeak();
    }
}
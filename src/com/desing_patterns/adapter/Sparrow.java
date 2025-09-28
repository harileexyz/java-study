package com.desing_patterns.adapter;

// A concrete implementation of a bird
class Sparrow implements Bird {
    public void fly() {
        System.out.println("Sparrow is flying.");
    }
    public void makeSound() {
        System.out.println("Chirp chirp!");
    }
}

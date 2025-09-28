package com.desing_patterns.adapter;


// --- The INCOMPATIBLE class from a third-party library ---
// We cannot change this class. It has a 'squeak' method, not 'makeSound'.
class ToyDuck {
    public void squeak() {
        System.out.println("Squeak squeak!");
    }
}
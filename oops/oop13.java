// Interface

// Could only have abstract methods (methods without a body)
// and public, static, and final variables by default.
// Used to achieve abstraction and multiple inheritances.
// Represents the IS-A relationship.
// Any class can extend only 1 class, but can any class implement an infinite number of interfaces.
// Interface can't extend class
// Used to achieve loose coupling.

import java.io.*;

interface In1 {

    // public, static and final
    final int a = 10;

    // public and abstract
    void display ();
}

// A class that implements the interface.
class Main implements In1 {

    public void display() {
        System.out.println ("Yoooo");
    }

    // Driver Code
    public static void main(String args[]) {
        Main obj = new Main();
        obj.display();
        System.out.println(obj.a);
    }
}
// Abstract Keywords - eg2

import java.io.*;
import java.util.*;


// Abstract Class A
abstract class A {

    // Method without body
    abstract void m1();

    // Concrete methods allowed in abstract class
    void m2 () {
        System.out.println("This is a concrete method m2.");
    }
}

// Concrete Class B
class B extends A {

    void m1() {
        System.out.println("B's implementation of m1.");
    }

}


// Class 3 - Association b/w first 2 classes
// Associated through their objects
public class Main {
    public static void main(String args[]) {
        
        // Object created
        B b = new B();
        b.m1();
        b.m2();
    }
}
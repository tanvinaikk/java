// Multiple Inheritance 

// Java doesn't support multiple inheritances
// Using an interface it can achieve multiple inheritances.

import java.io.*;
import java.lang.*;
import java.util.*;

// Base or Parent Class 
class A {
    public void printA () {
        System.out.println ("A");
    }
}

// Child Class B inherits from A
class B extends A {
    public void printB () {
        System.out.println ("B");
    }
}

// Child Class C inherits from A
class C extends A {
    public void printC () {
        System.out.println ("C");
    }
}

// Child Class D inherits from A
class D extends A {
    public void printD () {
        System.out.println ("D");
    }
}

// Driver Class
class Main {

    public static void main(String args[]) {

        // Object of class B
        B obj_B = new B();
        // Call method from A, B
        obj_B.printA();
        obj_B.printB();

        // Object of class C
        C obj_C = new C();
        // Call method from A, C
        obj_C.printA();
        obj_C.printC();

        // Object of class D
        D obj_D = new D();
        // Call method from A, D
        obj_D.printA();
        obj_D.printD();

    }
}
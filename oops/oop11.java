// Multilevel Inheritance 
// C => B => A

import java.io.*;
import java.lang.*;
import java.util.*;

// Base or Parent Class 
class One {
    public void printOne () {
        System.out.println ("Oneee");
    }
}

// Child Class 2 inherits from 1
class Two extends One {
    public void printTwo () {
        System.out.println ("Twooo");
    }
}

// Child Class 3 inherits from 2
class Three extends Two {
    public void printThree () {
        System.out.println ("Threeee");
    }
}

// Driver Class
class Main {

    public static void main(String args[]) {

        // Object of class Three
        Three obj = new Three();

        // Call method from 1, 2, 3
        obj.printOne();
        obj.printTwo();
        obj.printThree();

    }
}
// Define static methods in interfaces
// that can be called independently without an object in JDK 8 

import java.io.*;

interface In1 {

    final int a = 10;
    static void display () {
        System.out.println("hello");
    }
}

// A class that implements the interface.
class Main implements In1 {

    // Driver Code
    public static void main(String args[]) {

        // Can be called without obj
        In1.display(); 
    }
}
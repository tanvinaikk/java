// How Diamond Problem
// Is Handled in case of Default Methods

import java.io.*;

// Interface 1
interface API {

    // Default method
    default void show () {
        System.out.println("Default API");
    }
}

// Interface 2
interface Interface1 extends API {

    // Abstract method
    void display();
}

// Interface 3
interface Interface2 extends API {

    // Abstract Method
    void print();
}


// Main class implementation
class Main implements Interface1,Interface2 {

    // Overriding the abstract method from Interface1
    public void display () {
        System.out.println("Display from Interface1");
    }

    // Overriding the abstract method from Interface2
    public void print () {
        System.out.println("Print from Interface2");
    }

    // Driver Code
    public static void main(String args[]) {

        // Object
        Main obj = new Main();

        // Calling methods from both interfaces
        obj.show(); // Default API method
        obj.display();  // Interface1 overriden method
        obj.print();    // Interface2 overriden method
    }
}
// Functional interface

// Used & executed by representing the interface with an annotation as @FunctionalInterface.
// Can contain only one abstract method. 
// Can include any quantity of default and static methods. 
// Can call Lambda expressions as the instance of functional interface.

public class Main {
    public static void main(String args[]) {
        
        // Lambda expression to create the object
        new Thread(() -> {
            System.out.println("New thread created");
        }).start();

    }
}
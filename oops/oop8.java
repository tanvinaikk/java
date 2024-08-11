// Copy Constructor 
// Not in-built like C++
// pass object of same class to that of other
import java.io.*;

class Sample {
    String name;
    int id;

    // Parameterized Constructor
    Sample (String name, int id) {
        this.name = name;
        this.id = id;
    }

    // Copy Constructor
    Sample (Sample obj) {
        this.name = obj.name;
        this.id = obj.id;
    }
}

class Main {

    public static void main(String args[]) {

        // Invoke parameterized constructor
        System.out.println("First Object");
        Sample user1 = new Sample ("Tanvi", 25);
        System.out.println("Name :" + user1.name
                           + " and Id :" + user1.id);

        System.out.println();

        // Invoke copy constructor
        Sample user2 = new Sample(user1);
        System.out.println(
            "Copy Constructor used Second Object");
        System.out.println ("Name :" + user2.name
                           + " and Id :" + user2.id);
        
    }
}
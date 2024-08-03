// Abstract Keywords

import java.io.*;
import java.util.*;

// Parent Class
abstract class bank {
    abstract void printInfo();
}

// Child Class
class employee extends bank {

    void printInfo() {
        String name = "Tanvi";
        int empId = 54;
        float salary = 55.2F;

        System.out.println(name + " " + empId + " " + salary);
    }

}


// Class 3 - Association b/w first 2 classes
// Associated through their objects
public class Main {
    public static void main(String args[]) {
        
        // Object created
        bank db = new employee();
        db.printInfo();
    }
}
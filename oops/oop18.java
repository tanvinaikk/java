// In general, the development process is step by step:

// Level 1 – interfaces: It contains the service details.
// Level 2 – abstract classes: It contains partial implementation.
// Level 3 – implementation classes: It contains all implementations.
// Level 4 – Final Code / Main Method: It have access of all interfaces data.

import java.io.*;

// Level 1
interface Bank {
    void deposit();
    void withdraw();
    void loan();
    void account();
}

// Level 2
abstract class Dev1 implements Bank {
    public void deposit () {
         System.out.println("Your deposit Amount :" + 100);
    }
}

abstract class Dev2 extends Dev1 {
    public void withdraw () {
        System.out.println("Your withdraw Amount :" + 50);
    }
}

// Level 3
class Dev3 extends Dev2 {
    public void loan () {}
    public void account () {}
}

// Level 4
class Main implements B {

    // Driver Code
    public static void main(String args[]) {
        Dev3 obj = new Dev3();
        obj.loan();
        obj.account();
        obj.deposit();
        obj.withdraw();
    }
}
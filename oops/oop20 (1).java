// Lambda Expressions - example

// Note: lambda expressions can only be used to implement functional interfaces.
// Here, it implements via Consumer Functional Interface.
// Consumer - accepts single input argument and returns no result. 

import java.util.ArrayList;

public class Main {
    public static void main(String args[]) {
        
        // ArrayList - {1, 2, 3, 4}
        ArrayList<Integer> arr = new ArrayList<Integer> ();
        arr.add(1);
        arr.add(2);
        arr.add(3);
        arr.add(4);

        // Lambda expression to print all elements of arr
        arr.forEach(n -> System.out.println(n));

        // Lambda to print even nos.
        arr.forEach (n -> {
            if (n % 2 == 0)
                System.out.println(n);
        });
    }
}
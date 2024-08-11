// Lambda Expressions
// instances of functional interfaces

// A function that can be created without belonging to any class.
// A lambda expression can be passed around as if it was an object and executed on demand.

// lambda operator -> body

interface Add {

    // Abstract Func
    void sampleAbs(int x);

    // Non-abstract or default func
    default void sampleDef () {
        System.out.println("Hello");
    }
} 

public class Main {
    public static void main(String args[]) {
        
        Add obj = (int x) -> System.out.println(2*x);

        obj.sampleAbs(5);
    }
}
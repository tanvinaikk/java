// Lambda Expression with Multiple parameters

public class Main {

    interface Inter1 {
        int operation (int a, int b);
    }

    interface Inter2 {
        void sayMsg (String msg);
    }

    // Performs Inter1's operation on a and b
    private int operate (int a, int b, Inter1 obj) {
        return obj.operation(a, b);
    }

    public static void main(String args[]) {
        
        // This lambda expression implements 'Inter1' interface
        Inter1 add = (int x, int y) -> x + y;

        // This expression also implements
        // 'Inter1' interface
        Inter1 multiply = (int x, int y) -> x * y;

        // Object to test
        Main obj = new Main();

        // Add 2 nos. using lambda
        System.out.println ("Addition is " + obj.operate(3, 3, add));

        // MUltiply 2 nos. using lambda
        System.out.println ("Multiplication is "
                           + obj.operate(3, 3, multiply));

        // This expression implements 'Inter2' interface
        Inter2 obj2 = msg -> System.out.println("Hello" + msg);

        obj2.sayMsg (" tanviii!!!");
    }
}
// Interface in another Interface
// interface Test {
//     interface Yes {
//         void show();
//     }
// }

// Interface inside a class
class Test {
    interface Yes {
        void show();
    }
}

// Access -- class.interface
class Testing implements Test.Yes {
    public void show () {
        System.out.println("show method of interface");
    }
}

public class Main {
    public static void main(String args[]) {
        Test.Yes obj;
        Testing t = new Testing();
        obj = t;
        obj.show();
    }
}
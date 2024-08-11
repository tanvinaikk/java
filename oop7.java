// Constructor Overloading

public class Main {

    // 1 arg
    Main (String name) {
        System.out.println("Constructor with one "
                           + "argument - String : " + name);
    }

    // 2 args
    Main (String name, int id) {
        System.out.println(
            "Constructor with two arguments : "
            + " String and Integer : " + name + " " + id);

    }

    // 1 arg but diff than before
    Main (long id) {
        System.out.println(
            "Constructor with one argument : "
            + "Long : " + id);
    }

    public static void main(String args[]) {

        // Invoke 1 arg constructor
        Main user1 = new Main("Tanvi");

        // Invoke 2 args constructor
        Main user2 = new Main("Tanvi", 26);

        // Invoke 1 diff arg constructor
        Main user3 = new Main(325614567);
    }
}
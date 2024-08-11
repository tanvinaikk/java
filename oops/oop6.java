// Parameterized Constructor

public class Main {

    // Data Members
    String name;
    int id;

    // Constructor
    Main (String name, int id) {
        this.name = name;
        this.id = id;
    }

    public static void main(String args[]) {
        // Invoke Constructor
        Main user = new Main("Tanvi", 23);
        System.out.println("Name :" + user.name
                           + " and Id :" + user.id);
    }
}
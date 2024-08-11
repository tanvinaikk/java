// Initializinf a java object

public class Main {

    // Instance Variables
    String name;
    String breed;
    int age;
    String color;

    // Constructor Declaration
    public Main (String name, String breed, int age, String color) {
        this.name = name;
        this.breed = breed;
        this.age = age;
        this.color = color;
    }

    // Method 1 - Get Name
    public String getName() {
        return name;
    }

    // Method 2 - Get Breed
    public String getBreed() {
        return breed;
    }

    // Method 3 - Get Age
    public int getAge() {
        return age;
    }

    // Method 4 - Get Color
    public String getColor() {
        return color;
    }


    // toString() method allows you to define how an object should be represented as a string. 
    @Override public String toString() {
        return ("Hi my name is " + this.getName()
                + ".\nMy breed,age and color are "
                + this.getBreed() + "," + this.getAge()
                + "," + this.getColor());
    }

    public static void main(String args[]) {

        // Object of Main
        Main s1 = new Main("sheru", "german shepherd", 5, "white");
        System.out.println(s1.toString());
    }
}
// Abstract Keywords - eg3

import java.io.*;
import java.util.*;


// Abstract Class
abstract class Shape {

    // Method without body
    public abstract double getArea();
}

// Concrete Class 1
class Circle extends Shape {

    private double radius;

    // Constructor
    public Circle (double radius) {
        this.radius = radius;
    }

    // Abstract method imple
    public double getArea () {
        return Math.PI * radius * radius;
    }

}

// Concrete Class 2
class Rectangle extends Shape {

    private double height;
    private double width;

    // Constructor
    public Rectangle (double height, double width) {
        this.height = height;
        this.width = width;
    }

    // Abstract Method imple
    public double getArea () {
        return width * height;
    }
}


public class Main {
    public static void main(String args[]) {
        
        // Circle
        Circle circle = new Circle (5);
        System.out.println("Circle area: "
                           + circle.getArea());

        // Rectangle
        Rectangle rect = new Rectangle(5.5, 2.1);
        System.out.println("Rectangle area: "
                           + rect.getArea());
    }
}
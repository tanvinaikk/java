// Inheritance
import java.io.*;


// Base Class
class Bicycle {
   
   // Two fields
   public int gear;
   public int speed;

    // Constructor
    public Bicycle (int gear, int speed) {
        this.gear = gear;
        this.speed = speed;
    }

    // 3 Methods
    public void applyBrake (int decrement) {
        speed -= decrement;
    }
    public void speedUp (int increment) {
        speed += increment;
    }

    // toString() method to print info of Bicycle
    public String toString() {
        return ("No of gears are " + gear + "\n"
                + "speed of bicycle is " + speed);
    }
}


// Derived Class
class MountainBike extends Bicycle {

    // MountainBike subclass adds one more field
    public int seatHeight;

    // Constructor
    public MountainBike (int gear, int speed, int startHeight) {
        // Invoking base-class(Bicycle) constructor
        super(gear, speed);

        this.seatHeight = startHeight;
    }

    // MountainBike subclass adds one more method
    public void setHeight (int newVal) {
        seatHeight = newVal;
    }

    // overriding toString() method
    // of Bicycle to print more info
    @Override public String toString()
    {
        return (super.toString() + "\nseat height is "
                + seatHeight);
    }
}


// Driver Class
class Main {

    public static void main(String args[]) {
        MountainBike mb = new MountainBike (3, 100, 25);
        System.out.println(mb.toString());
    }
}
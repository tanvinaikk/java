// Real-world example of Interfaces

import java.io.*;

interface Vehicle {

    // All are the abstract methods.
    void changeGear (int a);
    void speedUp (int a);
    void applyBrakes (int a);
}

class Bicycle implements Vehicle {

    int speed;
    int gear;

    // To change gear
    @Override
    public void changeGear (int newGear) {
        gear = newGear;
    }

    // To increase speed
    @Override
    public void speedUp (int increment) {
        speed = speed + increment;
    }

    // To decrease speed
    @Override
    public void applyBrakes (int decrement) {
        speed = speed - decrement;
    }

    public void printStates () {
        System.out.println("speed: " + speed
            + " gear: " + gear);
    }
}


class Bike implements Vehicle {

    int speed;
    int gear;

    // To change gear
    @Override
    public void changeGear (int newGear) {
        gear = newGear;
    }

    // To increase speed
    @Override
    public void speedUp (int increment) {
        speed = speed + increment;
    }

    // To decrease speed
    @Override
    public void applyBrakes (int decrement) {
        speed = speed - decrement;
    }

    public void printStates () {
        System.out.println ("speed: " + speed
            + " gear: " + gear);
    }
}


class Main {

    // Driver Code
    public static void main(String args[]) {

        // Instance of Bicycle
        Bicycle bicyc = new Bicycle();
        bicyc.changeGear(2);
        bicyc.speedUp(3);
        bicyc.applyBrakes(1);

        System.out.println("Bicycle present state :");
        bicyc.printStates();

        // Instance of Bike
        Bike bikeeee = new Bike();
        bikeeee.changeGear(3);
        bikeeee.speedUp(4);
        bikeeee.applyBrakes(2);

        System.out.println("Bike present state :");
        bikeeee.printStates();
    }
}
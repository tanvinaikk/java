// Create Thread using Lambda

// forEach() method is of Iterable interface that is used to iterate through a collection. Here it takes an argument of Consumer type interface. This is a functional interface having only one abstract method called accept(). Since it is a functional interface, a lambda expression can be passed.
// Use Runnable Interface for lambda. 


public class Main {
    public static void main(String args[]) {
        
        Runnable myThread = () -> {

            // Used to set custom name to the current thread
            Thread.currentThread().setName("myThread");
            System.out.println (Thread.currentThread().getName() + " is running");
        };

        // Instantiating Thread class by passing Runnable
        // reference to Thread constructor
        Thread run = new Thread (myThread);

        // Starting the thread
        run.start();
    }
}
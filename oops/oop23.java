// Multithreading using lambda expressions

public class Main {
    public static void main(String args[]) {
        
        Runnable basic = () -> {

            // Used to set custom name to the current thread
            String threadName = Thread.currentThread().getName();
            System.out.println ("Running common task by " + threadName);
        };

        // Instantiating two thread classes
        Thread thread1 = new Thread (basic);
        Thread thread2 = new Thread (basic);

        // Running two threads for the same task
        thread1.start();
        thread2.start();
    }
}
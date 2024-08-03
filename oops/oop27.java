// Serializable interface 

import java.io.*; 

class A implements Serializable {
        int i;
        String s;

        // Class A constructor
        public A (int i, String s) {
            this.i = i;
            this.s = s;
        }
    }

public class Main {

    public static void main(String args[])
        throws IOException, ClassNotFoundException {

        A ans = new A (20, "tanvi");

        // Serializing ans
        FileOutputStream fos = new FileOutputStream("xyz.txt");
        ObjectOutputStream oos = new ObjectOutputStream(fos);
        oos.writeObject(ans);

        // De-serializing ans
        FileInputStream fis = new FileInputStream ("xyz.txt");
        ObjectInputStream ois = new ObjectInputStream (fis);
        A hmm = (A)ois. readObject();  //down-casting object??

        System.out.println(hmm.i+" "+hmm.s); 


        // Closing Streams
        oos.close();
        ois.close();
    }
}
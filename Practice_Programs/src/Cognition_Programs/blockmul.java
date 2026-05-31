package Cognition_Programs;
// Class that provides synchronized method for printing multiplication table
class Table1 {
    // Synchronized method to ensure only one thread accesses it at a time
    public synchronized void printable(int n) {
        for (int i = 1; i <= 10; i++) {
            System.out.println(n + " x " + i + " = " + (n * i));
            try {
                Thread.sleep(100); // Small delay to simulate processing
            } catch (InterruptedException e) {
                System.out.println(e);
            }
        }
    }
}
// Thread class for printing table of 5
class Thread3 extends Thread {
    Table t;

    Thread3(Table t) {
        this.t = t;
    }

    public void run() {
        t.printable(5);
    }
}
// Thread class for printing table of 7
class Thread4 extends Thread {
    Table t;

    Thread4(Table t) {
        this.t = t;
    }

    public void run() {
        t.printable(7);
    }
}

// Main class to test the threads
public class blockmul {
    public static void main(String[] args) {
        Table obj = new Table(); // Shared object (single lock)

        Thread3 t1 = new Thread3(obj);
        Thread4 t2 = new Thread4(obj);

        t1.start();
        t2.start();
    }
}

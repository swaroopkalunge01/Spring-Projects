package Cognition_Programs;
class DaemonThread extends Thread {
 @Override
 public void run() {
   System.out.println("Running the Daemon Thread");
 }
}
public class Daemon_thread {
    public static void main(String[] args) {
        DaemonThread t1 = new DaemonThread();
        t1.setDaemon(true);
        t1.start();
        System.out.println("Main Thread is running");
    }
}
package Multithreading;

public class Thread_Using_Interface implements Runnable{
	public void run() {
		System.out.println("Thread task 2");
	}
	public static void main(String[] args) {
		Thread_Using_Interface t = new Thread_Using_Interface();
		Thread th = new Thread(t);
		th.start();
	}
}
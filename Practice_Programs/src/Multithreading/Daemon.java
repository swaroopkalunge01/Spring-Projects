package Multithreading;

public class Daemon extends Thread{
	public void run() {
		if(Thread.currentThread().isDaemon()) {
			System.out.println("Daemon Thread");
		}else {
			System.out.println("Child Thread");
		}
		System.out.println("This Is Daemon Thread");
		}
	public static void main(String[] args) {
		System.out.println("Main Thread");
		Daemon t = new Daemon();
		t.setDaemon(true);
		t.start();
		
		try{
		Thread.sleep(2000);
		}catch(InterruptedException e){
			System.out.println("Thread Inturrupted");
		}
	}
}
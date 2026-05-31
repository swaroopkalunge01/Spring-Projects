package Java_Kunal.simpleprograms;

class P extends Thread {
	public void run() {
		String name = Thread.currentThread().getName();
		for (int i = 1; i <= 3; i++) {
			System.out.println(name);
		}
	}
}

public class Multithread_SUSPEND {
	public static void main(String[] args) {
		P t1 = new P();
		P t2 = new P();
		P t3 = new P();

		t1.setName("Kunal");
		t2.setName("Aniket");
		t3.setName("Vedant");

		t1.start();

		t2.start();

		t3.start();
		// t2.resume();
	}
}
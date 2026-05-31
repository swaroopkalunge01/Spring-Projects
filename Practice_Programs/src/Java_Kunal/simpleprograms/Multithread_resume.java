package Java_Kunal.simpleprograms;

class Sa extends Thread {
	public void run() {
		String name = Thread.currentThread().getName();
		for (int i = 1; i <= 3; i++) {
			System.out.println(name);
		}
	}
}

public class Multithread_resume {

	public static void main(String[] args) {
		S t1 = new S();
		S t2 = new S();
		S t3 = new S();

		t1.setName("Kunal");
		t1.setName("Aniket");
		t1.setName("Vedant");

		t1.start();

		t2.start();

		t3.start();
	}
}
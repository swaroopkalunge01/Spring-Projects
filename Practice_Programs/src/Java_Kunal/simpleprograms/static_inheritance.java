package Java_Kunal.simpleprograms;

interface Writable {
	void write();
  
	static int cube(int x) {
		return x * x * x;
	}

	static char[] words(int i) {
		// TODO Auto-generated method stub
		return null;
	}
}

abstract class Sentence implements Writable {
	public void draw() {
		System.out.println("writing Sentence");
	}
}

public class static_inheritance {
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Writable d = new Sentence("I Am Writing Sentence");
		d.write();
		System.out.println(Writable.words(4));
	}
}
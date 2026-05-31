package Java_Kunal.simpleprograms;
import java.util.Vector;
public class Vector_Anothr {

	public static void main(String[] args) {
		Vector<String> mammle=new Vector<>();
		mammle.add("Dog");
		mammle.add("Horse");

		//using index number

		mammle.add(2,"Cat");

		System.out.println("Vector:" +mammle);

		//using addAll()

		Vector<String>animals=new Vector<>();

		animals.add("elephant");

		animals.addAll(mammle);

		System.out.println(" new Vector:" +animals);

	}

	}




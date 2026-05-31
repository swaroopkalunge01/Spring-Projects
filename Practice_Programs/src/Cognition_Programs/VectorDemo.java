package Cognition_Programs;
import java.util.ArrayList;
public class VectorDemo {
	public static void main(String[] args) {
			ArrayList<String> mammle = new ArrayList<>();
			mammle.add("Dog");
			mammle.add("Horse");
			mammle.add(2, "Cat");
			System.out.println("ArrayList: " + mammle);
			ArrayList<String> animals = new ArrayList<>();
			animals.add("Crocodile");
			animals.addAll(mammle);
			System.out.println("New ArrayList: " + animals);
	}
}
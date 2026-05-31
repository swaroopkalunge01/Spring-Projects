package Java_Kunal.simpleprograms;
import java.util.ArrayDeque;

public class Array_Deque {
	public static void main(String[] args) {
		ArrayDeque<String>Name = new ArrayDeque<>();
		Name.push("Anita");
		Name.push("Kunal");
		Name.push("Sahil");
		Name.push("Aniket");
		Name.push("Shreeraj");
		System.out.println(Name);
		Name.pop();
		System.out.println(Name);
		Name.pop();
		System.out.println(Name);
	}
}
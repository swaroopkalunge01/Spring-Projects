package Java_Kunal.simpleprograms;

import java.util.Stack;
import java.util.Vector;

public class Stack_Vector {

	public static void main(String[] args) {
		Stack<String>Name=new Stack();
		Name.push("Kunal");
		Name.push("Aniket");
		Name.push("Aditya");
		Name.push("Vedant");
		Name.push("Nimish");
		System.out.println(Name);
		Name.pop();
		System.out.println(Name);
		Vector<String> vect=new Vector<>();
		vect.addAll(Name);
		System.out.println("VECTOR");
	}
}
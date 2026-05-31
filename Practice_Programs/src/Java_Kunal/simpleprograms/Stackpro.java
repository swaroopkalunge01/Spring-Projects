package Java_Kunal.simpleprograms;

import java.util.Stack;

public class Stackpro {

	public static void main(String[] args) {
		Stack<String>Name=new Stack();
		Name.push("Aniket");
		Name.push("Kunal");
		Name.push("Vedant");
		Name.push("Shreeraj");
		Name.push("Nimish");
		
		System.out.println(Name);
		Name.pop();
		System.out.println(Name);
		Name.pop();
		System.out.println(Name);
		

	}

}

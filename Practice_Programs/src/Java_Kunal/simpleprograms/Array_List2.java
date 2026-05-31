package Java_Kunal.simpleprograms;

import java.util.ArrayList;

public class Array_List2 {
	public static void main(String[] args) {
		ArrayList<String>Name = new ArrayList<String>();
		Name.add("ankit");
		Name.add("ankush");
		Name.add("veena");
		Name.add("teena");
		Name.add(2,"rohit");
		Name.remove(2);
		Name.set(1,"mona");
		System.out.println(Name);
		System.out.println(Name.get(3));
		System.out.println(Name.get(1));
	}
}
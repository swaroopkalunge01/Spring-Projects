package Java_Kunal.simpleprograms;

import java.util.ArrayList;

public class Arraylist {
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ArrayList<String> Name = new ArrayList<String>();
		Name.add("Ankit");
		Name.add("Kunal");
		Name.add("Aniket");
		Name.add("Vedant");
		Name.add(2, "Nimish");
		Name.remove(2);
		Name.set(1, "Shreeraj");
		System.out.println(Name);
		System.out.println(Name.get(3));
	}
}
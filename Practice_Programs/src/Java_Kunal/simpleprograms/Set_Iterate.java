package Java_Kunal.simpleprograms;

import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

public class Set_Iterate {

	public static void main(String[] args) {
		Set<String> h =new HashSet<String>();
		//creating object of set of type string
		
		
		
		
		//adding element into hashset
		h.add("Kunal");
		h.add("Vedant");
		h.add("Aniket");
		
		//adding the duplicate elements
		h.add("Kunal");
		
		//displying the hashset
		System.out.println(h);

		
	//removing the items from hashset
		//using remove() method
		
		h.remove("Aniket");
		System.out.println("Set after removing" + "Aniket:"  +h);
		
		//iterating over hash itrms
		System.out.println("Iterating over set");
		
		//iterating through iterators
		Iterator<String> i =h.iterator();
		
		while (i.hasNext())
			System.out.println(i.next());

	}

}

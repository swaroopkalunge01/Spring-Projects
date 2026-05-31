package Java_Kunal.simpleprograms;

import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;

public class Linked_HashSet {

	public static void main(String[] args) {
		Set<String> lh = new LinkedHashSet<String>();
		
		//add ele into lh
		
		
		lh.add("Kunal");
		lh.add("Aniket");
		lh.add("Vendant");
		
		
		//add duplicate ele in lh
		lh.add("Kunal");
		
		//disply the lh
		System.out.println(lh);
		
		
		//removing ele fro lh
		//using remove()
		
		lh.remove("Aniket");
		System.out.println("Set after removing" + "Aniket:" + lh);
		
		System.out.println("Iterating over set:");
		Iterator<String> i = lh.iterator();


		while (i.hasNext())
			System.out.println(i.next());
		
		

	}

}

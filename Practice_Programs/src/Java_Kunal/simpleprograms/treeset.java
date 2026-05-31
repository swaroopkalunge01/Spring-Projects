package Java_Kunal.simpleprograms;

import java.util.Iterator;
import java.util.TreeSet;

public class treeset {



	public static void main(String[] args) {

		TreeSet<String> al=new TreeSet<String>();

		al.add("Ravi");

		al.add("Vijay");

		al.add("Ajay");

		al.add("mivan");

Iterator<String> itr=al.iterator();

while(itr.hasNext()) {

	System.out.println(itr.next());

}

	}
}
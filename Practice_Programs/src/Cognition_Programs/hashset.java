package Cognition_Programs;
import java.util.HashSet;
import java.util.TreeSet;
public class hashset {
	public static void main(String[] args) {
		HashSet<Double>Name=new HashSet<>();  
		Name.add(14.14);
		Name.add(34.12354);
		Name.add(2354.235);
		Name.add(99.3);
		Name.add(99.3);
		// Name.add(null); // TreeSet does not allow null, so these lines are commented out
		// Name.add(null);	
		System.out.println(Name);
		System.out.println();
		TreeSet<Double>test=new TreeSet<>(); 
		test.addAll(Name);
		System.out.println(test);
	}
}
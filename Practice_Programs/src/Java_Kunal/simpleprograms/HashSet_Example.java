package Java_Kunal.simpleprograms;
import java.util.HashSet;
import java.util.TreeSet;

public class HashSet_Example
{

	
	public static void main(String[] args)
	{
		HashSet<Double>Name=new HashSet<>();
		Name.add(14.14);
		Name.add(34.12345);
		Name.add(2354.235);
		Name.add(99.3);
		Name.add(99.3);
		
	//Name.add(null);
	//Name.add(null);
		
		System.out.println(Name);
		System.out.println();
		
		TreeSet<Double>test=new TreeSet<>(); // tree set it does sorting in order 
		test.addAll(Name);                   
		System.out.println(test);
	}
}

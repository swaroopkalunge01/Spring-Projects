package Java_Kunal.simpleprograms;

public class StringImmutable2 {

	public static void main(String[] args) {
		String a="kunal";
		System.out.println(a);
		
		String b="kunal";
		System.out.println(b);
		
		a= a.concat("Patil"); //front a is tsken for forceful 
		System.out.println(a);

	}
}

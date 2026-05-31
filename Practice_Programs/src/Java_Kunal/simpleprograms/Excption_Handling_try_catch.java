package Java_Kunal.simpleprograms;

public class Excption_Handling_try_catch {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
System.out.println("main method statrted");
   int a =10, b = 5, c;
   try {
	   c =a/b;
	   System.out.println(c);
   }
   catch(Exception q)
   {
	   System.out.println("Arithmatic exception");
   }
   System.out.println("main method ended");
	}
	
}

package Java_Kunal.simpleprograms;
import java.util.Vector;
import java.util.Stack;
public class Vector_Example {

		public static void main(String[] args) {



			Stack<String>Name=new Stack();  //LIFO

			Name.push("Anita");

			Name.push("Varsha");

			Name.push("Neeta");

			Name.push("Meena");

			Name.push("Teena");

			System.out.println(Name);

			Name.pop();

			System.out.println(Name);

			Vector<String> vect=new Vector<>();	
			vect.addAll(Name);
			

			System.out.println("VECTOR" +vect);
		}
}



	

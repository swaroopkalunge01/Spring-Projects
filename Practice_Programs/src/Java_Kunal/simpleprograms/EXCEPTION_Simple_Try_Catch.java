package Java_Kunal.simpleprograms;

public class EXCEPTION_Simple_Try_Catch {
	
		public static void main(String[] args) {

			System.out.println("main method started");

			int a=10,b=0,c;

			try {

				c=a/b;

				System.out.println(c);

			}

			catch(Exception q)

			{

				System.out.println("Arithmatic exception");

			}

			System.out.println("main method ended");
		}
	}
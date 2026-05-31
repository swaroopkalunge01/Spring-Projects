package Java_Kunal.simpleprograms;

public class Exception_TRY_CATCH_FINALLY {

	public static void main(String[] args) {
		
		try {
			System.out.println("inside try block");
			
			int data=25/0;
			
			//System.out.println(data); 
			
			
		}

		
		catch(ArithmeticException e) {
			
			System.out.println("Exception Handled");
			
			System.out.println(e);
		}
		
			finally {
				System.out.println("finally block is always executed");
				
			}
			 System.out.println("rest of the code...");    
	}
}

			
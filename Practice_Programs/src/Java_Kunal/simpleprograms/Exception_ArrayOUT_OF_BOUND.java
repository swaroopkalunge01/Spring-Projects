package Java_Kunal.simpleprograms;

public class Exception_ArrayOUT_OF_BOUND {

	public static void main(String[] args) {
		  
		try {
			
			try {
				
				System.out.println("going to divide by zero");
				
				int b=25/0;
			}
			
			catch(ArithmeticException e)
			
			{
				
				System.out.println(e);
			}
			
			
			try {
				int a[]=new int[5];
				
				a[3]=4;
				
			}
			
			 catch(ArrayIndexOutOfBoundsException e)  

		    {  

		       System.out.println(e);  

		    }    

		    System.out.println("other statement");    

		  }  

		  //catch block of outer try block  

		  catch(Exception e)  

		  {  

		    System.out.println("handled the exception (outer catch)");  

		  }    
		
		  System.out.println("normal flow..");
		  
		 }    
		}  
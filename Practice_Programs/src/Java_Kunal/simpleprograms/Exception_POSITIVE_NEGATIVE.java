package Java_Kunal.simpleprograms;

public class Exception_POSITIVE_NEGATIVE {
	public static void validate(int n) {
		if(n<0) {
			
			throw new ArithmeticException("number is negative");
		}
		else {
			System.out.println("number is positive");
		}
	}
	
	//main method
	public static void main(String args[]) {
		validate(5); ///we can checkage
		System.out.println("rest of the code......");
	}

}

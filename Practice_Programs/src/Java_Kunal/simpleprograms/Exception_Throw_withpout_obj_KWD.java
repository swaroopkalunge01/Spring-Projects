package Java_Kunal.simpleprograms;

public class Exception_Throw_withpout_obj_KWD {

	public static void validate(int age) {
		if(age<18) {
			
			throw new ArithmeticException("Person is not eligible for vote");
		}
		else {
			System.out.println("Person is eligible for vote");
		}
	}
	
	//main method
	public static void main(String args[]) {
		validate(13); ///we can checkage
		System.out.println("rest of the code......");
	}

}

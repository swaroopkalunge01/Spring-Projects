package Java_Kunal.simpleprograms;

public class Exception_ODD_EVEN {

	static void checkEven(int number) {
        if (number % 2 != 0) 
        {
        	
            throw new ArithmeticException("Error - The number is not even");
        } 
        else 
        {
            System.out.println("Valid - It's an even number");
        }
    }

    public static void main(String[] args) {
        checkEven(7);  // Try with 7 
    }
}


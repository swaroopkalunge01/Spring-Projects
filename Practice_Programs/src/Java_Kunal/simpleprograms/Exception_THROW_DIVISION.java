package Java_Kunal.simpleprograms;

public class Exception_THROW_DIVISION 
{

    static void divide(int a, int b) 
    {
    	
        if (b == 0) 
        
        {
            throw new ArithmeticException("Division error - Cannot divide by zero.");
          
        } 
        else
        
        {
            System.out.println("Result = " + (a / b));
        }
    }

    public static void main(String[] args) {
        divide(10,0);  // Division by zero
    }
}



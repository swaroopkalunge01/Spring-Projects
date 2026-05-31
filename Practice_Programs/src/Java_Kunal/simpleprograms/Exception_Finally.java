package Java_Kunal.simpleprograms;
//finally block is executed after try_catch block
//the rest of the code is executed normally
//handles the arithmetic exception/ divide by zero
public class Exception_Finally {    
    public static void main(String args[]){   

    try {    

      System.out.println("Inside try block");  

    // below code throws divide by zero exception  

     int data=25/0;    

    // System.out.println(data);    

    }   

    // handles the Arithmetic Exception / Divide by zero exception  

    catch (ArithmeticException e){  

      System.out.println("Exception handled");  

      System.out.println(e);  

    }   

    // executes regardless of exception occurred or not   
//finally block dosent depend on the try block
    //it executes and clean the rest of the code dependently
    finally {  

      System.out.println("finally block is always executed");  

    }    

    System.out.println("rest of the code...");    

    }    

  } 

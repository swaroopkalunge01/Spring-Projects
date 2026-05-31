package Java_Kunal.simpleprograms;

public class Final_keyword {

	
		// TODO Auto-generated method stub
//final is the keyword and access modifier which is used to 

//apply restrictions on a class, method or variable.

//Final keyword is used with the classes, methods and variables.

//1) Once declared, final variable becomes constant and cannot be modified.

//(2) final method cannot be overridden by sub class.

//(3) final class cannot be inherited.

//Final method is executed only when we call it.
  //declaring final variable  

  final int age = 18;  

  void display() {  
  // reassigning value to age variable   

  // gives compile time error  

// int  age = 55; 

System.out.println(age); 
  }
  public static void main(String[] args) {
	  Final_keyword obj = new Final_keyword();  

  // gives compile time error  

  obj.display();  

  }  

}  
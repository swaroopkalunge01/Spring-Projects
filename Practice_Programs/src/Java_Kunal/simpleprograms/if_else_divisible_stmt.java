package Java_Kunal.simpleprograms;

public class if_else_divisible_stmt {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int n=15;
		
  if(n%2==0)
  {
	  System.out.println("even");
	  
	  if(n%6==0)
	  {
		  System.out.println("divisible by 6");
	  }
	  else {
		  System.out.println("not divisible by 6");
	  }
  }
  else {
	  System.out.println("odd");
	  
	  if(n%3==0) {
		  System.out.println("divisible by 3");
	  }
	  else {
		  System.out.println("not divisible by 3");
	      }
       }
	}
  }
	 
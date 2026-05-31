package Java_Kunal.simpleprograms;

public class Use_Of_Throw {
  static void fun()
  {
	  try {
		  throw new NullPointerException("demo");
	  }
	  catch(NullPointerException e) {
		  System.out.println("caught inside fun()");
		  
		  throw e;

	  }
  }
  
	public static void main(String[] args) {
		// TODO Auto-generated method stub
try {
	fun();
}

catch(NullPointerException e) {
	System.out.println("caughrt in main.");
         }
	}

}

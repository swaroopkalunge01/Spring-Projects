package Java_Kunal.simpleprograms;

public class nested_if_stmt {

	public static void main(String[] args) {
		
 String address = "Nashik, India";
 if (address.endsWith("India"))
  
 {
 if(address.contains("Nashik"))
 
 

	 System.out.println("Your city is Nashik");
 
 
 else if(address.contains("Pune"))
 {
    System.out.println("Your city is Pune");
	}
 else
 {
	 System.out.println(address.split(",")[0]);
 }
 }
      else
 {
	 System.out.println("You are not living in India");
 }
	}
}

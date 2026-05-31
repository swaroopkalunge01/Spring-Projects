package Java_Kunal.simpleprograms;

public class Exception_NUMBER_FORMAT {

	public static void main(String[] args) {
		
		
		String str ="kunal";
		
		try {
			
			
			int a =Integer.parseInt(str);
			
			System.out.println(a);
			
			System.out.println("String number format exception");
		}
		
		catch(Exception e)
		{
			
			System.out.println("String" + str +  "cant converted into integer");
			
		}
	}
}

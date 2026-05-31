package Java_Kunal.simpleprograms;
public class Exception_STACK_FLOW {

	
	//method 1
	public static void methodOne() {
		
		methodTwo();
	}
	
	public static void methodTwo()
	{
		methodOne();
	}
	
	public static void main(String[] args)
	{
		methodOne();
	}

}

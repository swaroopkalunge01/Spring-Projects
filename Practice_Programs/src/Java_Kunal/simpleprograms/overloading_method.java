package Java_Kunal.simpleprograms;

public class overloading_method {
static int add(int a, int b)
{
	return a+b;
}
	static double add(double a, double b)
	{
		return a+b;
	}
	public static void main(String[] args)
	{
		System.out.println(add(11,11));
		System.out.println(add(12.3,12.6));
	}

}

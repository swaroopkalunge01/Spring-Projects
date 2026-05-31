package Java_Kunal.simpleprograms;

public class staticLocal {

	//int c=30    //instance variable
	static int a=10;   
	
	void fun()
	
	{
		int b=20;
		
		System.out.println(a+ " "+b);
		++a;++b;
	}
public static void main(String args[])
{
	staticLocal ref=new staticLocal();
	//system.out.println(a.c);
	ref.fun();
	ref.fun();
}
}
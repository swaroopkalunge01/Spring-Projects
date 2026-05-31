package Java_Kunal.simpleprograms;
public class Singleton1 
{

//single ton allows to  create only one object or class/ referfence to create it

	public static void main(String[] args) {

		testsingle a=testsingle.getinstance();

		testsingle a1= testsingle.getinstance();

		System.out.println("a "+a.toString());

		System.out.println("a1 "+a.toString());



	}

	

}



class testsingle

{

	static testsingle obj=new testsingle();

	

	private testsingle()

	{

	}

	public static testsingle getinstance()

	{

		return obj;

	}

	}
package Java_Kunal.simpleprograms;
class f extends Thread

{

	public void run()

	{

		for(int i=1;i<=5;i++)

		{

		System.out.println("Moze");	

		}

	}

}
public class Multithread1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		f t=new f();

		t.start();

		

		for(int i=1;i<=5;i++)

		{

		System.out.println("Placement");	

		}
	}

}

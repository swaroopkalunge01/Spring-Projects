package Java_Kunal.simpleprograms;
class C extends Thread

{
	public void run()

	{

		try

		{

		for(int i=1;i<=3;i++)

		{

			System.out.println("t1 thread running");

			Thread.sleep(2000);  //wait

		}

		}

		catch(InterruptedException i)

		{

			System.out.println("t1 thread terminated");

		}		

	}

}

public class Interrupt
{
	public static void main(String[] args)

	{

		C t1=new C();

		//t1.interrupt();

		t1.start();

		t1.interrupt();

	}

}



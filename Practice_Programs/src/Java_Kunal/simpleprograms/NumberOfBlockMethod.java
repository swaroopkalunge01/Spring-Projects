package Java_Kunal.simpleprograms;

class msg

{

	public void show(String name)

	{

		synchronized(this)

		{

			for(int i=1;i<=3;i++)

			{

				System.out.println("how are u " +name);

				}

		}

	}

}

class ourThread extends Thread

{

	msg m;

	String name;

	ourThread(msg m,String name)

	{

		this.m=m;

	    this.name=name;

	}

	public void run()

	{

		m.show(name);

	}

}

	



public class NumberOfBlockMethod 

{

	public static void main(String args[])

	{

		msg m=new msg();  //m has lock

		ourThread t1=new ourThread(m,"Alis");

		ourThread t2=new ourThread(m,"Eisha");



		t1.start();

		t2.start();

	}

}
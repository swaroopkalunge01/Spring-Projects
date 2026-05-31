package Java_Kunal.simpleprograms;
class Multithread_Extends_class extends Thread

{

	static int bal=5000;

	static int withdraw;

	Multithread_Extends_class(int withdraw)

	{

		this.withdraw=withdraw;

	}

	public static synchronized void withdraw()

	{

	String name=Thread.currentThread().getName();

	if(withdraw<=bal)

	{

		System.out.println(name + " withdrawn money");

		bal=bal-withdraw;

	}

	else

	{

		System.out.println("Insufficient balance");



	}

}

public void run()

{

	withdraw();

}

}

class staticmul

{

	public static void main (String args[])

{

	Bank obj=new Bank(5000);

	

	Thread t1=new Thread(obj);

	Thread t2=new Thread(obj);



	t1.setName("raju");

	t2.setName("sumo");

	

	Bank obj2=new Bank(5000);

	

	Thread t3=new Thread(obj);

	Thread t4=new Thread(obj);

	

	t3.setName("seema");

	t4.setName("meena");

	

	t1.start();

	t2.start();

	t3.start();

	t4.start();



}

}
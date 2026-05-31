package Java_Kunal.simpleprograms;
class Bank extends Thread
{
	static int bal=10000;
	static int withdraw;
	Bank(int withdraw)
	{
		this.withdraw=withdraw;
	}
	public static synchronized void withdraw()
	{
		String name=Thread.currentThread().getName();
		if(withdraw<=bal)
		{
			System.out.println(name  +" withdrawn money");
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
class Multithreading_Static_Synchronized2 
{
	public static void main(String[] args) 
	{
		Bank obj=new Bank(10000);
		
		Thread t1=new Thread(obj);
		Thread t2=new Thread(obj);
		
		t1.setName("Kunal");
		t2.setName("Shreeraj");
		
		Bank obj2=new Bank(10000);
		
		Thread t3=new Thread(obj);
		Thread t4=new Thread(obj);
		
		t3.setName("Aniket");
		t4.setName("Vedant");
		
		t1.start();
		t2.start();
		
		t3.start();
		t4.start();
	}

}



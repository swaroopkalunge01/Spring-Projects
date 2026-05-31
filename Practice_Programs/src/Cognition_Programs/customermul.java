package Cognition_Programs;
class Bus implements Runnable
{
	int available=1,passenger;
	Bus(int passenger)
	{
		this.passenger=passenger;//passenger=1
	}
	public synchronized void run()  //t1 t2 t3
	{
		String name=Thread.currentThread().getName();
		if(available>=passenger)
		{
			System.out.println(name + " Reserved Seat..!");
			available=available-passenger;
		}
		else
		{
			System.out.println("sorry seat not available..");
		}
	}
}
public class customermul {
	public static void main(String[] args) {
		Bus r= new Bus(1);
		Thread t1=new Thread(r);
		Thread t2=new Thread(r);
		Thread t3=new Thread(r);
		t1.setName("Ram");
		t2.setName("Sheela");
		t3.setName("Raju");
		t1.start();
		t2.start();
		t3.start();
	}
}
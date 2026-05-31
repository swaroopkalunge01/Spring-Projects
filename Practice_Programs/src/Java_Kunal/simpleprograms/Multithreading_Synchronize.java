package Java_Kunal.simpleprograms;
class Bus implements Runnable
{
	int available=1, passanger;
	 Bus(int passanger)
	 {
		 this.passanger=passanger;  //passanger=1
	 }
	 public synchronized void run()   //t1 t2 t3
	 {
		 String name=Thread.currentThread().getName();
		 if(available>=passanger)
		 {
			System.out.println(name+" Reserved Seat ....!");
			available=available-passanger;
		 }
		 else
		 {
			 System.out.println("Sorry seat not available");
		 }
	 }
}
public class Multithreading_Synchronize 
{

	public static void main(String[] args) 
	{
		Bus r=new Bus(1);
		
		Thread t1=new Thread(r);
		Thread t2=new Thread(r);
		Thread t3=new Thread(r);
		
		t1.setName("Kunal");
		t2.setName("Vedant");
		t3.setName("Aniket");
		
		t1.start();
		t2.start();
		t3.start();
	}
}
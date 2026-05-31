package Java_Kunal.simpleprograms;

public class Multithread_YIELD extends Thread
{
	public void run()
	{
		for(int i=0; i<=3; i++)
		System.out.println(Thread.currentThread().getName());
		}

	public static void main(String[] args) 
	{	
   Multithread_YIELD t1=new Multithread_YIELD();
   Multithread_YIELD t2=new Multithread_YIELD();
   
   t1.start();
   t2.start();
   for(int i=0; i<3; i++)
   {
	   t1.yield();
	   System.out.println(Thread.currentThread().getName()+" in control");
   }
	}
}
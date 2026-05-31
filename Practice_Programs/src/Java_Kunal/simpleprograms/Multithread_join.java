package Java_Kunal.simpleprograms;
class D extends Thread
{
	public void run()
	{
		String name=Thread.currentThread().getName();
		for(int i=1; i<=3; i++)
		{
			System.out.println(name);
		}
	}
}
public class Multithread_join {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
  
		  D t1=new D();
		  D t2=new D();
		  D t3=new D();
		  
		  t1.setName("Thread 1");
		  t1.setName("Thread 2");
		  t1.setName("Thread 3");
		  
		  t2.start();
		  t1.start();
		  
		  t3.start();
		  
		  try
		  {
			  t3.join();
		  }
		  catch(InterruptedException i)
		  {
			  
		  }
		  //t2.start();
		  //t1.start();
		  //String name=Thread.currentThread().getName();
		  //for(int i=1; i<=3; i++)
		  //{
		  //system.pout.println(name);
		  //}
	}

}



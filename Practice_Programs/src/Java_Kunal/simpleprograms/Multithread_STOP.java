package Java_Kunal.simpleprograms;
class S extends Thread {
	public void run()
	{
		String name=Thread.currentThread().getName();
		for(int i=1; i<3; i++)
		{
			System.out.println(name);
		}
	}
}
public class Multithread_STOP {

	public static void main(String[] args) {
		
  S t1=new S();
  S t2=new S();
  S t3=new S();
  
  t1.setName("Thread 1");
  t1.setName("Thread 2");
  t1.setName("Thread 3");
  
  t1.start();
  t2.start();
  t3.start();
  
  
  t2.stop();
  
	}

}

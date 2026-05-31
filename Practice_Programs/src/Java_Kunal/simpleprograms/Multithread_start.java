package Java_Kunal.simpleprograms;
class S1 extends Thread {
	public void run()
	{
		String name=Thread.currentThread().getName();
		for(int i=1; i<=3; i++)
		{
			System.out.println(name);
		}
	}
}
public class Multithread_start {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
  S1 t1=new S1();
  S1 t2=new S1();
  S1 t3=new S1();
  
  t1.setName("Thread 1");
  t1.setName("Thread 2");
  t1.setName("Thread 3");
  
  t1.start();
  t2.start();
  t3.start();
	}
}
package Java_Kunal.simpleprograms;
class E implements Runnable
{
	public void run()
	{
		try
		{
			for(int i=1; i<=5; i++)
			{
				System.out.println("Welcome");
				Thread.sleep(2000);
			}
		}
		catch(InterruptedException i)
		{
			
		}
	}
}
class Multithread_Implement {

	public static void main(String[] args)throws InterruptedException
	{
		E r=new E();
		Thread t=new Thread(r);
		t.start();
		for(int i=1; i<=5; i++)
		{
			System.out.println("Kunal");
		   }
        }
     }
package Cognition_Programs;
class total extends Thread
{
	int total=0;
	public void run()
	{
		synchronized(this)
		{
			for(int i=1;i<=10;i++)
			{
				total=total+100;
			}
				this.notify();
		}
	}
}
public class notifymul 
{
	public static void main(String args[])throws InterruptedException
	{
		total te=new total();
		te.start();
		synchronized(te)
		{
			te.wait();
			System.out.println("Total earning :  "+te.total+" Rs ");
		}
	}
}


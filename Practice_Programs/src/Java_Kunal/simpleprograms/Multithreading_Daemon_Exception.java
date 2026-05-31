package Java_Kunal.simpleprograms;

public class Multithreading_Daemon_Exception extends Thread 
{
public void run() 
{
	System.out.println("Name:"+Thread.currentThread().getName());

	System.out.println("Daemon:"+Thread.currentThread().isDaemon());
}
public static void main(String[] args)
{
	Multithreading_Daemon_Exception  t1=new Multithreading_Daemon_Exception ();

	Multithreading_Daemon_Exception t2=new Multithreading_Daemon_Exception ();
	t1.start();
	t1.setDaemon(true);      //will throw exception here
	t2.start();

}
}
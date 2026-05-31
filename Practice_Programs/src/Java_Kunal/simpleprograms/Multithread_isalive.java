package Java_Kunal.simpleprograms;
class I extends Thread
{
	public void run()
	{
		System.out.println("is Alive method");
	}
}
public class Multithread_isalive {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
I t1=new I();
I t2=new I();

t1.start();
System.out.println(t1.isAlive());
//t1.start();
//System.out.println(t1.isAlive());

t2.start();
	}

}
  
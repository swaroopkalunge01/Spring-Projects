package Java_Kunal.simpleprograms;
class threads extends Thread

{

	public void run()

	{

		String n=Thread.currentThread().getName();

		for(int i=1;i<=3;i++)

		{

			System.out.println(n);

		}

	}

}
public class MultiThread2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		threads t1=new threads ();

	     threads t2=new threads ();

	     threads  t3=new threads();

	      

	      t1.setName("Kunal");

	      t2.setName("Rajendra");

	      t3.setName("Patil");

		

	      t1.start();

		t2.start();

		t3.start();

		

		String n=Thread.currentThread().getName();

		for(int i=1;i<=3;i++)

		{

			System.out.println(n);

		}
	}

}

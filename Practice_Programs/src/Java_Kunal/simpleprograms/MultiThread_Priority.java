package Java_Kunal.simpleprograms;

	class Y extends Thread

	{

		public void run()

		{

			System.out.println(Thread.currentThread().getName());

			System.out.println(Thread.currentThread().getPriority());



		}

	}
class MultiThread_Priority {
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Y t1=new Y();

	      Y t2=new Y();

	      Y t3=new Y();

	      

	      t1.setName("thread 1");

	      t2.setName("thread 2");

	      t3.setName("thread 3");

		

	      t1.setPriority(1);

	      t2.setPriority(2);

	      t3.setPriority(5);

		

	      t1.start();

		t2.start();

		t3.start();
	}

}

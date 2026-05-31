package Java_Kunal.simpleprograms;

public class one_zero_one_pattern_loop {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
  int a=1,b=0;
  for(int i=1; i<=5; i++)
  {
	  for(int j=1; j<=i; j++)
	  {
		  if(j%2==0)
		  {
			  System.out.print(b+"");
			  }
	  else
	{
		  System.out.print(a+"");
	}
  }
	  System.out.println();
	}
	}
}


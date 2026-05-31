package Java_Kunal.simpleprograms;
import java.io.IOException;
public class Exception_THROW_WITH_THROWS {

	void m()throws IOException
	{
          throw new IOException("device error"); //checked exception		
	}
	
	void n()throws IOException
	{
		m();
	}
	
	void p()
	{
		try
		{
			n();
		}
		catch(Exception e)
		{
			System.out.println("exception handles");
		}
	}
	public static void main(String[] args) {
		Exception_THROW_WITH_THROWS obj=new Exception_THROW_WITH_THROWS();
		
		obj.p();
		
		System.out.println("normal flow");

	}

}

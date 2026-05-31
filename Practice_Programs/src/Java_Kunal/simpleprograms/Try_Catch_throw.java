package Java_Kunal.simpleprograms;
import java.io.IOException;

public class Try_Catch_throw
{
	void m()throws IOException{
		throw new IOException("device error");
	}
void n()throws IOException
{
	m();
}
void p() {
	try {
		n();
	}
	catch(Exception e) {System.out.println("exception handling");
	
	}
}
	public static void main(String args[]) throws IOException
	{
		Try_Catch_throw obj =new Try_Catch_throw();
		obj.p();
		obj.n();
		System.out.println("normal flow....");
	}

}


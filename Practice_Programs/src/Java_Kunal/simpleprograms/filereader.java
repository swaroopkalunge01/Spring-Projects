package Java_Kunal.simpleprograms;
import java.io.FileReader;
import java.io.IOException;
public class filereader
{
	public static void main(String[] args) throws IOException
	{
		FileReader f=new FileReader("C:\\javaprogram.txt");

	int i;
		while((i=f.read())!=-1)
		{
			System.out.println((char)i);
		}
	}
}
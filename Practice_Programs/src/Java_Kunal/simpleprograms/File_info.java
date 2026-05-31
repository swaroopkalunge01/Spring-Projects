package Java_Kunal.simpleprograms;
import java.io.File;
public class File_info {
	public static void main(String[] args) {
		File f=new File("D:\\javaprogram.txt");

		if(f.exists())
		{
			System.out.println("File Name : "+ f.getName());

			System.out.println("File getAbsolutePath : "+ f.getAbsolutePath());

			System.out.println("File canWrite : "+ f.canWrite());

			System.out.println("File canRead : "+ f.canRead());

			System.out.println("File length : "+ f.length());

		}



		else

		{

			System.out.println("file does not exists");

		}

	}



}
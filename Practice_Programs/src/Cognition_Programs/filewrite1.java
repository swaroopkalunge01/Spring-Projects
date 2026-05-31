package Cognition_Programs;
import java.io.FileWriter;
import java.io.IOException;
public class filewrite1{
    public static void main(String[] args)throws IOException{ 
        FileWriter f = new FileWriter("E:\\swaroop.txt");
		f.write("Welcome To Java Programming My Name Is Swaroop");

		f.close();
		System.out.println("Successfully data write in file");
    }

}
package Java_Kunal.simpleprograms;

import java.io.File;
import java.io.IOException;

public class File_handling {

	public static void main(String[] args) throws IOException {
    File f=new File("D:\\javaprogram.txt");
    if(f.createNewFile())
    {
    	System.out.println("file successfully created");
    }
    else
    {
    	System.out.println("File already Exists");
    }
	}
}

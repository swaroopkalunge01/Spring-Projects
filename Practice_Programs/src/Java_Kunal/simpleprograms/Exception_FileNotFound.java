package Java_Kunal.simpleprograms;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class Exception_FileNotFound{
	
	// Java program to illustrate 

		// FileNotFoundException 



		// All output and input streams 

		// are available in java.io package

		



		

		  public static void main(String[] args) throws IOException 

		  {

		       

		    // creating object of FileReader

		    FileReader reader = new FileReader("File.txt");

		    

		    // passing FileReader to

		    // buffered reader

		    BufferedReader br = new BufferedReader(reader);

		    

		    // declaring empty string 

		    String data =null;

		    

		    // while loop to read data 

		    // and printing them

		    while ((data = br.readLine()) != null) 

		    {
		        System.out.println(data);
		    }

		    // closing the object
		    br.close();
		}
}


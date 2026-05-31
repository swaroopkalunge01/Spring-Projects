package Java_Kunal.simpleprograms;

import java.io.FileWriter;
import java.io.PrintWriter;

public class List_Of_Numbers {
   private static int[] list = {5,6,7,8,9,2};
	public static void main(String[] args) {	
		PrintWriter out = null;
		try {
			System.out.println("Entering try statement");
			
			out = new PrintWriter(new FileWriter("outputfile.txt"));
			
			for(int i = 0; i < 7; i++)
			{
				out.println("vlaue at: " + i + " = " + list[i]);
			}
		} catch(Exception e) {
			System.out.println("Exception => " + e.getMessage());
		}
		
		finally {
			if (out != null) {
				System.out.println("closing PrintWriter");
					
					out.close();
			} else {
				System.out.println("Printwriter not open");
			}
		}
	}
}

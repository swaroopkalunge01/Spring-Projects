package Cognition_Programs;
import java.io.*;
public class filenot_foundException{
	  public static void main(String[] args) throws IOException{
	    FileReader reader = new FileReader("file.txt");
	    BufferedReader br = new BufferedReader(reader);
	    String data =null;
	    while ((data = br.readLine()) != null){
	        System.out.println(data);
	    }
	    br.close();
	}
}
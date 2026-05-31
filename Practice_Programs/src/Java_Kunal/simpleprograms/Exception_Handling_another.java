package Java_Kunal.simpleprograms;
import java.io.FileReader;
import java.io.IOException;
public class Exception_Handling_another {

	public static void main(String[] args) {
		try {
			FileReader reader = new FileReader("file.txt");
		}
		catch(IOException e) {
			System.out.println("An error occured:" + e.getMessage());
		}
 
	}

}

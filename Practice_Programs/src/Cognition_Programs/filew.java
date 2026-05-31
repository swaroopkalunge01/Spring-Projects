package Cognition_Programs;
import java.io.*;
public class filew{
    public static void main(String[] args) throws IOException{
        File t =new File("Desktop");
		if(t.createNewFile()){
			System.out.println("File Successfully create..");
		}
		else{
			System.out.println("Already Exist file..");
		}
    }
}
package Cognition_Programs;
import java.io.File;

public class fileDetails{
    public static void main(String[] args){
        File f = new File("E:\\swaroop.txt");
        if (f.exists()) {
            System.out.println(f+" "+f.getName());

            System.out.println("File Name :- "+f.getAbsolutePath());

            System.out.println("File Name :- "+f.canWrite());

            System.out.println("File Name :- "+f.canRead());

            System.out.println("File Name :- "+f.length());       
        }else{
            System.out.println("The File Does Not Exists...");
        }
    }
}

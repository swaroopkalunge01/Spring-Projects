package Cognition_Programs;
import java.io.FileReader;
import java.io.IOException;

public class filereader {
    public static void main(String[] args) {
        try {
            FileReader r = new FileReader("E:\\sk.txt");
            int i;
            while ((i = r.read()) != -1) {
                System.out.print((char) i); // use print instead of println for proper formatting
            }
            r.close(); // always close the reader
        } catch (IOException e) {
            System.out.println("An error occurred: " + e.getMessage());
        }
    }
}

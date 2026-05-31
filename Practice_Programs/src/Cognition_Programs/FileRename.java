package Cognition_Programs;
import java.io.File;

public class FileRename {
    public static void main(String[] args) {
        File original = new File("E:\\swaroop.txt");
        File renamed = new File("E:\\sk.txt");

        if (original.exists()) {
            boolean success = original.renameTo(renamed);
            if (success) {
                System.out.println("File renamed successfully.");
            } else {
                System.out.println("File rename failed.");
            }
        } else {
            System.out.println("Original file does not exist.");
        }
    }
}

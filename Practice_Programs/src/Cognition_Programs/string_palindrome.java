package Cognition_Programs;
import java.util.Scanner;
public class string_palindrome{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter String : ");
        String str = sc.next();
        String original = str;
        String rev = "";
        int len = str.length();
        for(int i = len-1;i>=0;i--){
            rev = rev+str.charAt(i);
        }
        if(original.equals(rev)){
            System.out.println(original+ " This is Palindrome");
        }else{
            System.out.println(original+ " This is not Palindrome");

        }
    }
}
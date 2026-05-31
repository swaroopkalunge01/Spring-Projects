package Cognition_Programs;
import java.util.Scanner;
public class factorial{
    public static void main(String[] args){
        System.out.println("Enter The Number : ");
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        long num = 1;

        for(int i =n;i>=1; i--){
            num = num*i;
        }
        System.out.println(num);
    }
}
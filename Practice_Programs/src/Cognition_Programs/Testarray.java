package Cognition_Programs;
import java.util.Scanner;
public class Testarray{
    public static void main(String[] args){
        int a[] = new int[10];
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        for(int i = 0;i<=10;i++){
            a[i] *= n;

        }


    }
}
package Cognition_Programs;
import java.util.Scanner;

public class kboatDiscount
{
    public static void main(String args[]) {
        Scanner in = new Scanner(System.in);
        System.out.print("Enter Name: ");
        String name = in.nextLine();
        System.out.print("Enter Purchase Amount: ");
        double amt = in.nextInt();
        int d = 0;
        
        if (amt <= 10000)
            d = 15;
        else if (amt <= 20000)
            d = 20;
        else
            d = 30;
            
        double discAmt = amt * d / 100.0;
        double finalAmt = amt - discAmt;
        
        System.out.println("Name: " + name);
        System.out.println("Purchase Amount: " + amt);
        System.out.println("Final Payable Amount: " + finalAmt);
    }
}
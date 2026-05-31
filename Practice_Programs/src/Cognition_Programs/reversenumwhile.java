package Cognition_Programs;
import java.util.Scanner;
	class reversenumwhile
	{
	public static void main(String args[])
	{
	System.out.println("Enter any Number: ");
	Scanner ref=new Scanner(System.in);
	int n=ref.nextInt();
	while(n>0)
	{
	int r=n%10;// 123=12.3 ,1.2,0.1
	System.out.print(r+" ");//3 2 1
	n=n/10;// 0
	}
	}
} 
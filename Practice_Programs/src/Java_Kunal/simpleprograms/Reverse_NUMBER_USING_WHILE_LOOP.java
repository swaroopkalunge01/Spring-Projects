package Java_Kunal.simpleprograms;

import java.util.Scanner;

public class Reverse_NUMBER_USING_WHILE_LOOP {

	public static void main(String[] args) {
		System.out.println("Enter any number: ");
		
		Scanner ref=new Scanner(System.in);
		
		int n=ref.nextInt();
		
		while(n>0)
		{
			int r=n%10; //123=12.3, 1.2, 0.1
			System.out.println("Reverse order is "+r);
			n=n/10; //0
			
		}
	}
		}
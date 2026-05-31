package Java_Kunal.simpleprograms;

import java.util.Scanner;

public class voting_using_scanner_class {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
int age;
System.out.println("enter age :");
try (Scanner ob = new Scanner(System.in)) {
	age=ob.nextInt();
}
	if(age>=18)
	{
System.out.println("eligible for voting");
}
	else
	{
		System.out.println("not eligible for voting");
	}
	}
}
package Java_Kunal.simpleprograms;

import java.util.Scanner;

public class reverse_string {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
String original,reverse="";
int i;
System.out.println("Enter the string to be reversed");
Scanner sc = new Scanner(System.in);
original=sc.next();
int length=original.length();
for(i=length-1;i>=0;i--)
{
	reverse=reverse+original.charAt(i);
}
System.out.println(reverse);
	}

}

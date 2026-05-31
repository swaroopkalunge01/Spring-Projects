package Array;

import java.util.Scanner;

public class firststring {
public static void main (String [] args) {
	
	Scanner sc=new Scanner(System.in);
	System.out.println("enter your String");
	String s= sc.nextLine();
	String m="";
	
	for (int i=s.length()-1; i>=0; i--) {
		m=m+s.charAt(i);
	}
	if(m.equals(s)) {
		System.out.println( m+ " is pallindrom");
	}else {
		System.out.println(s+ " is not pallindrom");
	}
	
}
	
}

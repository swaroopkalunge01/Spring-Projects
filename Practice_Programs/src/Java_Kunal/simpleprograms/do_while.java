package Java_Kunal.simpleprograms;
import java.util.Scanner;
public class do_while {

	//public static void main(String[] args) {
		//import java.util.Scanner;
		//public class MultiplicationTable {
		    public static void main(String[] args) {
		        Scanner sc = new Scanner(System.in);
		        System.out.print("Enter a number: ");
		        int num = sc.nextInt();
		        int i = 1;

		        do {
		            System.out.println(num + " x " + i + " = " + (num * i));
		            i++;
		        } while (i <= 10);
		    }
		//}

//		int i=1;
//		int n=5;
//		do {
//			System.out.println("4*i="+n*i);
//			i++;
//		}
//		while(i<=10);
    }
    	
	//10==}
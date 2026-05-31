package Java_Kunal.simpleprograms;
import java.util.Scanner;
public class scannerclass1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
int a;
System.out.println("enter data");
try (Scanner ob = new Scanner(System.in)) {
	a=ob.nextInt();
}
System.out.println("Get data " +a);

	}

}

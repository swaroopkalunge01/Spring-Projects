package Java_Kunal.simpleprograms;
import java.util.Scanner;
public class scannerclassALLFUNCTIONS 
{

	public static void main(String[] args) 
	{
		// TODO Auto-generated method stub
  String s="Hello this is a java Programming";
  Scanner sc=new Scanner(s);
  
  System.out.println("Boolean result" +sc.hasNext());
  System.out.println("String"+sc.nextLine());
  sc.close();
  
  System.out.println(".......Enter your Details.....");
  Scanner sc1=new Scanner(System.in);
  System.out.println("Enter your Name");
  
  String name=sc.next();
  System.out.println("Name:"+name);
  
  System.out.println("Enter your age");
  int i=sc.nextInt();
  System.out.println("Age is:"+i);
  
  System.out.println("Enter your salary");
  double d=sc1.nextDouble();
  System.out.println("Salary is:"+d);
  
  sc1.close();

}

}


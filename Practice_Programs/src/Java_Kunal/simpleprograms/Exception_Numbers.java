package Java_Kunal.simpleprograms;

public class Exception_Numbers {
	public static void  print(int a,int b)
    {
        System.out.println("Addition of Positive Integers :"+(a+b));
    }
   
   public static void main(String[] args) {
   int n1=7;
   int n2=-5;
    if(n1>=0 && n2>=0)
    {
        Exception_Numbers.print(n1,n2);
    }
    else
    {
        throw new IllegalStateException("Either one or two numbers are not Positive Integer");
    }
   }
}

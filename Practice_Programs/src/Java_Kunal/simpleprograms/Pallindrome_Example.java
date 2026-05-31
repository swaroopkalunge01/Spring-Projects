package Java_Kunal.simpleprograms;

public class Pallindrome_Example {

	public static void main(String[] args) {
		int r,sum=0,temp;    

		  int n=121;//It is the number variable to be checked for palindrome  

		  

		  temp=n;  //121  

		  while(n>0) //12>0,1>0,0>0

		  {    

		   r=n%10;   //121%10=12.1,12%10=1.2,1%10=0.1

		   sum=(sum*10)+r; //0+1=1,10+2=12,12*10+1=121  

		   n=n/10;  //121/10=12.1,12/10=1.2,0/10=0

		  }    

		  if(temp==sum)    

		   System.out.println("palindrome number ");    

		  else    

		   System.out.println("not palindrome");    

		}  
	}
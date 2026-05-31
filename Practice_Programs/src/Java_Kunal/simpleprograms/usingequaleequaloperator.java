package Java_Kunal.simpleprograms;

public class usingequaleequaloperator {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
    String s1="Sachin";
    String s2="Sachin";
    String s3=new String("Sachin");
    
    System.out.println(s1==s2); //true because both refer to same instance
    
    
    System.out.println(s1==s3); //false beacause s3 refers to instance in nonpool
	}

}

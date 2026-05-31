package Java_Kunal.simpleprograms;//string are a object that allows us to store sequence of characters
                           //which may contain alpha, numeric values in closed in "Double cotes"

//why strings are immutable :- it contains method that perform certain operations on string like cocate, lenth
public class Immutable_string {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
 String a="Kunal"; //"a" is literal
 System.out.println(a);
 String b="Kunal";
 System.out.println(b);
 a= a.concat("Patil");
 System.out.println(a);
	}

}
//why string are immutable
//if override the same name then we cant change the string

//two types to create string object
//1.string literal
//2.new keyword



package Java_Kunal.simpleprograms;

public class Varags_example {
static void display(String... values) {
	System.out.println("display method invoked ");
	for(String s:values) {
		System.out.println(s);
	}
}
	public static void main(String[] args) {
     display();
     display("hello");
     display("my","name","is","varags");
     
	}
}

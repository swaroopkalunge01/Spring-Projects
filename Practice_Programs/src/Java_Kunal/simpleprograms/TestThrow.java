package Java_Kunal.simpleprograms;

public class TestThrow {
	void checknum(int num) {
	if(num<1){
		throw new ArithmeticException("\nNumber is negative, cannot print square");
	}else{
		System.out.println("square of " + num + " is " + (num * num));
	}
}
	// main method
public static void main(String[] args) {
           TestThrow obj = new TestThrow();
           obj.checknum(2);
           System.out.println("Rest of the code...");
    }
}
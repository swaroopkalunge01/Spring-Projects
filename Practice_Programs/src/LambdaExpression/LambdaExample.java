package LambdaExpression;

@FunctionalInterface
interface MathOperation{
	int operate(int a, int b);
}

public class LambdaExample {

	public static void main(String[] args) {
		MathOperation add = (a, b) -> a + b;
		MathOperation multiply = (a, b) -> a * b;
		
		System.out.println("10 + 5 = " + add.operate(10, 5));
		System.out.println("10 * 5 = " + multiply.operate(10, 5));
	}
}
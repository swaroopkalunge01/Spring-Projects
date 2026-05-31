package Cognition_Programs;
import java.util.Scanner;

public class calculator {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter first number: ");
        double a = sc.nextDouble();

        System.out.println("Enter second number: ");
        double b = sc.nextDouble();

        System.out.println("Enter operator (+, -, *, /): ");
        char op = sc.next().charAt(0);

        double result = 0;

        switch (op) {
            case '+':
                result = a + b;
                break;

            case '-':
                result = a - b;
                break;

            case '*':
                result = a * b;
                break;

            case '/':
                if (b != 0)
                    result = a / b;
                else {
                    System.out.println("Error: Cannot divide by zero");
                    return;
                }
                break;

            default:
                System.out.println("Invalid operator!");
                return;
        }
        System.out.println("Result = " + result);
        sc.close();
    }
}
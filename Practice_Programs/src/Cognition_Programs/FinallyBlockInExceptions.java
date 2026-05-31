package Cognition_Programs;
public class FinallyBlockInExceptions {

    public static void main(String[] args) {
        int a[] = new int[5];
        System.out.println("Hello World");
        try {
            System.out.println(a[3]);
        } catch (Exception e) {
            System.out.println("Exceptions Handled");
        } finally {
            System.out.println("I Will Run Always");
        }
        System.out.println("Bye World");
    }
}

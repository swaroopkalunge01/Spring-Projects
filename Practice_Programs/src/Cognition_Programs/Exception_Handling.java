package Cognition_Programs;
public class Exception_Handling {

    public static void main(String[] args) {
        /*    int a[] = new int[5];
        System.out.println("Hello Guys!");
        try {
            int result = 5 / 0;
            System.out.println(a[8]);
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Tried to access the out of bound exception");
        } catch (ArithmeticException e) {
            System.out.println(e.getStackTrace());
            System.out.println(e.getMessage());
            System.out.println(e);
        }
        System.out.println("Bye Guys!");
         */
        int a[] = new int[5];

        System.out.println("Hello Guys!");

        try {
            int result = 5 / 0;
            System.out.println(a[8]);

        } catch (Exception e) {
            System.out.println("All Exception Handled");
        }
    }
}

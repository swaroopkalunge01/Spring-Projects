package Cognition_Programs;
public class Pattern {
    public static void main(String[] args) {
        int n = 5;
        int mid = n / 2;

        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= mid; j++) {
                System.out.println(" ");
                for(int k =1;k<=5;k++){
                    System.out.println("*");
                }
            }
            System.out.println();
        }
    }
}

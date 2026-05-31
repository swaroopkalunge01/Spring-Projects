package Cognition_Programs;
/*import java.util.Scanner;
public class prime{
    public static void main(String[] args){
        int n, count = 0;
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Number n : ");
        n = sc.nextInt();
        for(int i = 1;i<=n;i++){
            if(n%i == 0){
                count++;
            }
        }
        if(count== 2){
            System.out.println(n+ "Is A Prime Number");
        }else{
            System.out.println(n+ "Is Not Prime Number");
        }
    }
}*/

public class prime{
    public static void main(String[] args){
        String s1 = "Sachin";
        String s2 = "Sachin";
        String s3 = "Ratannn";

        System.out.println(s1.compareTo(s2));//0
        System.out.println(s1.compareTo(s3));//1
        System.out.println(s3.compareTo(s1));//-1
    }
}
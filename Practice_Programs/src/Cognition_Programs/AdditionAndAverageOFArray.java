package Cognition_Programs;
public class AdditionAndAverageOFArray{
    public static void main(String[] args){
        int[] a = {22,15,65,39,71,55,99};
        int sum = 0;
        float average;
        for(int i = 0;i<a.length;i++){
            sum+= a[i];
        }
        average = sum/(a.length);
        System.out.println("The Sum is = "+sum);
        System.out.println("The Average is = " +average);
    }
}
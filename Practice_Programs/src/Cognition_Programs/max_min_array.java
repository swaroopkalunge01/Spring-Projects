package Cognition_Programs;
public class max_min_array{
    public static void main(String[] args){
        int[] a = {55,12,33,45,15,66,59,71,18};
        int max = a[0];
        int min = a[0];
        
        for(int i = 0;i<a.length-1;i++){
            if(a[i]>max){
                max = a[i];
            }
            if(a[i]<min){
                min = a[i];
            }
        }
        System.out.println("Maximum Number Is : "+max);
        System.out.println("Minimum Number Is : "+min);
    }
}
package Cognition_Programs;
import java.util.Arrays;
public class SortingArray{
    public static void main(String[] args){
        char[] arr = {'x','g','a','o','j','z','t','f'};
        Arrays.sort(arr);
        System.out.println("Sorted Characters : "+ Arrays.toString(arr));
    }
}
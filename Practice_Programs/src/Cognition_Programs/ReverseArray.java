package Cognition_Programs;
// import java.util.Arrays;
// import java.util.Collections;
// public class ReverseArray{
//     public static void main(String[] args){
//         Integer[] a = {9,2,8,7,3,6,4,1,5};

//         Arrays.sort(a, Collections.reverseOrder());
//         System.out.println(Arrays.toString(a));


//     }
// }
import java.util.Arrays;
public class ReverseArray {
    public static void main(String[] args) {
        int[] a = {9, 2, 8, 7, 3, 6, 4, 1, 5};

        Arrays.sort(a);
        reverse(a);
        System.out.println(Arrays.toString(a));
    }
    public static void reverse(int[] arr) {
        int left = 0, right = arr.length - 1;
        while (left < right) {
            int temp = arr[left];
            arr[left++] = arr[right];
            arr[right--] = temp;
        }
    }
}

package Array;

import java.util.Arrays;	
public class Second_Largest{
	static int getSecondLargest(int[] arr) {
		int n = arr.length;	
		Arrays.sort(arr);
	   
		for(int i = n - 2; i >= 0; i--) {
			if(arr[i] != arr[n-1]) {
				return arr[i];
			}
		}return -1;
	}
	public static void main(String[] args) {
		int[] arr = {11, 55, 15, 1, 10, 65, 1};
		System.out.println(getSecondLargest(arr));
	}
}
package Cognition_Programs;
public class ArrayRemove{
    public static void main(String[] args){
        
        int[] original = {1,2,3,4,5,6,7,8,6};
        int remove_value = 5;

        //First, Find How Many Times remove_value appears (to handle duplicates)
        int count=0;
        for(int num : original){
            if(num == remove_value){
                count++;
            }
        }
        //If remove_value is not found then print array it is
        if(count == 0){
            System.out.println("Value " +remove_value+ "not found in array.");
            for(int num : original){
                System.out.println(num+ " ");
            }
            return;
        }
        //creating new array with size reduced by count of removevalue
        int[] NewArray = new int[original.length-count];
        for(int i=0, j=0;i<original.length;i++){
            if(original[i]!=remove_value){
                NewArray[j++] = original[i];
            }
        }
        //print the new array
        for(int num : NewArray){
            System.out.print(num+ " ");
        }
    }
}
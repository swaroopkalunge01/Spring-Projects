package Java_Kunal.simpleprograms;

public class Exception_THROW_Array_Index_Validation 
{
	static void getElement(int[] arr, int index) 
	{
        if (index >= arr.length || index < 0) 
        {
            throw new ArrayIndexOutOfBoundsException("Invalid index - Out of array bounds.");
        } 
        else 
        {
            System.out.println("Element at index " + index + ": " + arr[index]);
        }
    }

    public static void main(String[] args) 
    {
        int[] myArray = {10, 20, 30};  //like array is of 0,1,2,3,4.......n
        getElement(myArray, 4);  // Invalid index
    }
}


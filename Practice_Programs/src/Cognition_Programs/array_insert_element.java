package Cognition_Programs;
import java.util.Arrays;

public class array_insert_element {
    public static void main(String[] args) {
        int[] my_array = {25, 12, 45, 65, 77, 32, 96, 13, 95};
        int index_position = 2;
        int new_value = 5;

        System.out.println("My Array : " + Arrays.toString(my_array));

        int[] new_array = new int[my_array.length + 1];

        for (int i = 0; i < index_position; i++) {
            new_array[i] = my_array[i];
        }
        new_array[index_position] = new_value;

        for (int i = index_position; i < my_array.length; i++) {
            new_array[i + 1] = my_array[i]; // Shifted by +1
        }
        System.out.println("New Array = " + Arrays.toString(new_array));
    }
}

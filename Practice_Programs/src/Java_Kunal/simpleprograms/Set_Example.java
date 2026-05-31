package Java_Kunal.simpleprograms;
import java.util.HashSet;
import java.util.Set;

public class Set_Example {
    public static void main(String[] args) {
        // Create a Set using HashSet
        Set<String> fruits = new HashSet<>();

        // Add elements to the set
        fruits.add("Apple");
        fruits.add("Banana");
        fruits.add("Orange");
        fruits.add("Apple"); // Adding a duplicate - it won't be added again

        // Print the set
        System.out.println("Fruits Set: " + fruits);

        // Get the size of the set
        System.out.println("Number of fruits: " + fruits.size());

        // Check if an element exists
        System.out.println("Does the set contain 'Banana'? " + fruits.contains("Banana"));
        System.out.println("Does the set contain 'Grape'? " + fruits.contains("Grape"));
    }
}
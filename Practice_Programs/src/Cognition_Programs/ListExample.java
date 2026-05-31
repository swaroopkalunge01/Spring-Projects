package Cognition_Programs;
import java.util.ArrayList;
import java.util.List;

public class ListExample{
    public static void main(String[] args){
        List<String> list = new ArrayList<>();
        list.add("Mango");
        list.add("Apple");
        list.add("Banana");
        list.add("Orange");
        printList(list);
    }
    public static void printList(List<String> list) {
        for (String item : list) {
            System.out.println(item);
        }
    }
}
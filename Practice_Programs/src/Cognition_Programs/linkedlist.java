package Cognition_Programs;
import java.util.LinkedList;
public class linkedlist{
    public static void main(String[] args) {
        LinkedList<String> name = new LinkedList<>();
        name.add("Anita");
        name.add("varsha");
        name.add("Anu");
        name.add("Anjali");
        name.add("Ankita");
        name.add(2,"payal");
        name.remove("Anita"); 
        for(String first : name){
            System.out.print(first);
            System.out.print(" ");
        }
        
}
}
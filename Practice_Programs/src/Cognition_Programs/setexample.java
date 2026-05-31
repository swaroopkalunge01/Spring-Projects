package Cognition_Programs;
import java.util.HashSet;
import java.util.Set;

public class setexample{
    public static void main(String[] args){
        Set s = new HashSet();
        s.add(300);
        s.add(200);
        s.add(100);
        s.add(null);
        s.add(null);
        System.out.println(s);
       
    }
}
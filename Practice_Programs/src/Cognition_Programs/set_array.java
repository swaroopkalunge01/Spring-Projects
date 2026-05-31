package Cognition_Programs;
import java.util.*;
import java.util.HashSet;
public class set_array {
 public static void main(String args[]){
     Set<Integer> a = new HashSet<>();
     a.addAll(Arrays.asList(new Integer[] { 1, 3, 2, 4, 8, 9, 0 }));
     Set<Integer> b = new HashSet<>();
   b.addAll(Arrays.asList(new Integer[] { 1, 3, 7, 5, 4, 0, 7, 5 }));
     Set<Integer> u = new HashSet<>(a);
     u.addAll(b);
     System.out.print("Union of the two Set ");
     System.out.println(u);
     Set<Integer> i = new HashSet<>(a);
     i.retainAll(b);
     System.out.print("Intersection of the two Set ");
     System.out.println(i);
     Set<Integer> d = new HashSet<>(a);
     d.removeAll(b);
     System.out.print("Difference of the two Set ");
     System.out.println(d);
 }
}
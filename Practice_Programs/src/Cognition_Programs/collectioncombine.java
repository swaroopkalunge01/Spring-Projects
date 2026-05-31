package Cognition_Programs;
import java.util.ListIterator;
import java.util.Iterator;
import java.util.HashMap;
import java.util.ArrayList;

public class collectioncombine{
    public static void main(String[] args){
        ArrayList<String> arr = new ArrayList<>();
        arr.add("Ankit");
        arr.add("Venna");
        arr.add("Pinky");
        System.out.println(arr);
        for(String str : arr){
            System.out.print(str + "\t" + str.length() + "\t");
            StringBuffer sc = new StringBuffer(str);
            System.out.println(sc.reverse());
        }
    Iterator <String> itr = arr.iterator();
        while(itr.hasNext()){
            String next = itr.next();
            System.out.println(next);
        }
        ListIterator <String> litr = arr.listIterator(arr.size());
        while(litr.hasPrevious()){
            String pre = litr.previous();
            System.out.println(pre);
        }
        // for each loop 
        arr.forEach(e->
        {System.out.println(e);
        });
        // Hashmap
        HashMap<String,Integer> course = new HashMap<>();
        course.put("java", 1000);
        course.put("python", 2000);
        System.out.println(course);

        course.forEach((e1,e2)->{
            System.out.println(e1+"=>"+ e2);
        });
    }
}
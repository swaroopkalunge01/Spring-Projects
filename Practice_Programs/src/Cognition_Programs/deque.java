package Cognition_Programs;
import java.util.ArrayDeque;
import java.util.Deque;
public class deque{
    public static void main(String[] args){
        Deque<String>deque=new ArrayDeque<>();
	    deque.offer("arvind");
	    deque.offer("vimal");
	    deque.offer("mukul");
	    deque.offer("jai");
	    System.out.println("After offerFirst Traversal..");
        for(String s:deque){
			System.out.println(s);
		}
	    deque.pollLast();
	    System.out.println("After pollLast()Traversal..");

        for(String s:deque){
			System.out.println(s);
		}
    }
}


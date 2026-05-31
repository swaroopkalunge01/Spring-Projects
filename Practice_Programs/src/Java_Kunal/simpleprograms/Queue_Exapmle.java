package Java_Kunal.simpleprograms;

import java.util.LinkedList;
import java.util.Queue;
public class Queue_Exapmle 
{



	public static void main(String[] args) {

		Queue<String>queue=new LinkedList<>();

		//add elements to the queue

		queue.add("apple");

		queue.add("banana");

		queue.add("cherry");

		System.out.println("Queue:"+queue);

		String front=queue.remove();

		System.out.println("removal element:"+front);

		System.out.println("Queue after removal:"+queue);

		queue.add("date");

		String peeked=queue.peek();

		System.out.println("peeked elements:"+peeked);

		System.out.println("queue after peek :"+queue);

	}



}

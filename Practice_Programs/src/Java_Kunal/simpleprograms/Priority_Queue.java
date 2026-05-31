package Java_Kunal.simpleprograms;

import java.util.PriorityQueue;

public class Priority_Queue {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		PriorityQueue<Integer>pq=new PriorityQueue<>();
		pq.add(4);
		pq.add(4);
		pq.add(2);
		pq.add(1);
		pq.add(3);
		
		
		System.out.println("Priority queue content:"   +pq);
		System.out.println("Head queue content:" +pq.peek());
		System.out.println("remove queue content:"    +pq.poll());
		System.out.println("Priority queue content:"  +pq);
	}   
	

}


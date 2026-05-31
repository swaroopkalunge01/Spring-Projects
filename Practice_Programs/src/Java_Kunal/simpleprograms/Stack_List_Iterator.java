package Java_Kunal.simpleprograms;

import java.util.ListIterator;
import java.util.Stack;
public class Stack_List_Iterator {
	public static void main(String[] args) {
	Stack<Integer>stk=new Stack<>();
	stk.push(119);
	stk.push(259);
	stk.push(359);
	
	ListIterator<Integer>ListIterator=stk.listIterator(stk.size());
		System.out.println("Iteration over the stack from top to bottom");
		while(ListIterator.hasPrevious())
		{
			Integer avg=ListIterator.previous();
			System.out.println(avg);
		}
	        }
	            }
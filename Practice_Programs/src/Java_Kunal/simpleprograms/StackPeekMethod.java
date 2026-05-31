package Java_Kunal.simpleprograms;

import java.util.Stack;

public class StackPeekMethod {

	public static void main(String[] args) {
		Stack<String>stk=new Stack<>();
		//pushing elements into stack
		stk.push("Banana");
		stk.push("Apple");
		stk.push("Mango");
		stk.push("Cherry");
		
		System.out.println("Stack:"  +stk);
		//access element from the top of the stack
		String fruits=stk.peek();
		//prints stack
		
		String fruit;
		System.out.println("Element at top:" +fruits);
	}

}

package Java_Kunal.simpleprograms;

import java.util.Stack;

public class Stack_Lambda {

	public static void main(String[] args) {
		Stack<Integer> stk=new Stack<>();
		//pushing element into stack
		stk.push(119);
		stk.push(203);
		stk.push(500);
		System.out.println("Iteration over the stack using forEach() from top to bottom");
        stk.forEach(n->{
    System.out.println(n);
        });
	}
}


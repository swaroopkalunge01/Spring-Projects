package Java_Kunal.simpleprograms;

import java.util.Stack;

public class Stack_Size {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
Stack<Integer> stk=new Stack();



stk.push(22);
stk.push(35);
stk.push(48);
stk.push(55);

boolean rslt=stk.empty();
System.out.println("Is the stack empty or not?");
int x=stk.size();
System.out.println("the stack is :"  +x);
	}

}

package com.srm;
import java.util.Stack;
public class StackBuiltDemo {

	public static void main(String[] args) {
		Stack<Integer> stack = new Stack<>();
		stack.push(10);
		stack.push(20);
		stack.push(30);
		System.out.println("Stack " + stack) ;
		System.out.println("Peek" + stack.peek());
		System.out.println("Poop" + stack.pop());
		System.out.println("stack after pop" + stack);
	}

}

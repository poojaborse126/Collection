package com.list;

import java.util.Stack;

public class StackDemo {

	public static void main(String[] args) {
		Stack<Integer> s = new Stack<Integer>();
		
		s.push(10);
		s.push(20);
		s.push(30);
		s.push(40);
		
		System.out.println(s);
		
		s.addFirst(11);
		System.out.println(s);
		
		System.out.println(s.elementAt(4));
		
		System.out.println(s.pop());
		System.out.println(s.push(55) + " " + s);
		System.out.println("Top: " + s.peek());
	}
}

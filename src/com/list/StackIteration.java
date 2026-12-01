package com.list;

import java.util.Iterator;
import java.util.Stack;

public class StackIteration {
	public static void main(String[] args) {
		Stack<String> names = new Stack<>();
		names.push("Rahul");
		names.push("Priya");
		names.push("Amit");
		names.push("Sneha");

		// 1. Simple For Loop
		System.out.println("Simple For Loop:");
		for (int i = 0; i < names.size(); i++) {
			System.out.println(names.get(i));
		}

		// 2. Enhanced For Loop
		System.out.println("\nEnhanced For Loop:");
		for (String name : names) {
			System.out.println(name);
		}

		// 3. Iterator
		System.out.println("\nIterator:");
		Iterator<String> itr = names.iterator();

		while (itr.hasNext()) {
			System.out.println(itr.next());
		}
	}
}

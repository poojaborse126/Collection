package com.list;

import java.util.LinkedList;

public class LinkedListMethods {
	public static void main(String[] args) {

		LinkedList<String> names = new LinkedList<>();
		names.add("Rahul");
		names.add("Priya");
		names.add("Amit");
		// Add first
		names.addFirst("Sneha");

		// Add last
		names.addLast("Rohit");
		System.out.println(names);
		// Remove first
		names.removeFirst();
		// Remove last
		names.removeLast();
		System.out.println(names);
		// Get first
		System.out.println(names.getFirst());
		// Get last
		System.out.println(names.getLast());
	}
}

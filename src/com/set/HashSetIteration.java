package com.set;

import java.util.HashSet;
import java.util.Iterator;

public class HashSetIteration {
	public static void main(String[] args) {
		HashSet<String> names = new HashSet<>();
		names.add("Rahul");
		names.add("Priya");
		names.add("Amit");
		names.add("Sneha");

		// 1. Enhanced For Loop
		System.out.println("Enhanced For Loop:");
		for (String name : names) {
			System.out.println(name);
		}

		// 2. Iterator
		System.out.println("\nIterator:");
		Iterator<String> itr = names.iterator();
		while (itr.hasNext()) {
			System.out.println(itr.next());
		}
	}
}

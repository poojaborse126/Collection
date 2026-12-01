package com.set;

import java.util.Iterator;
import java.util.LinkedHashSet;

public class LinkedHashSetIteration {
	public static void main(String[] args) {
		LinkedHashSet<String> names = new LinkedHashSet<>();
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

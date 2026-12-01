package com.set;

import java.util.Iterator;
import java.util.TreeSet;

public class TreeSetIteration {
	public static void main(String[] args) {
		TreeSet<Integer> numbers = new TreeSet<>();
		numbers.add(50);
		numbers.add(10);
		numbers.add(40);
		numbers.add(20);
		numbers.add(30);

		// 1. Enhanced For Loop

		System.out.println("Enhanced For Loop:");
		for (Integer num : numbers) {
			System.out.println(num);
		}

		// 2. Iterator
		System.out.println("\nIterator:");
		Iterator<Integer> itr = numbers.iterator();
		while (itr.hasNext()) {
			System.out.println(itr.next());
		}
	}
}

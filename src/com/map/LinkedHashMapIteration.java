package com.map;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;

public class LinkedHashMapIteration {
	public static void main(String[] args) {
		LinkedHashMap<Integer, String> students = new LinkedHashMap<>();
		students.put(103, "Amit");
		students.put(101, "Rahul");
		students.put(104, "Sneha");
		students.put(102, "Priya");
		// 1. Simple For Loop using array
		System.out.println("Simple For Loop:");
		Object[] entries = students.entrySet().toArray();
		for (int i = 0; i < entries.length; i++) {
			Map.Entry<Integer, String> entry = (Map.Entry<Integer, String>) entries[i];
			System.out.println(entry.getKey() + " " + entry.getValue());
		}

		// 2. Enhanced For Loop
		System.out.println("\nEnhanced For Loop:");
		for (Map.Entry<Integer, String> entry : students.entrySet()) {
			System.out.println(entry.getKey() + " " + entry.getValue());
		}

		// 3. Iterator
		System.out.println("\nIterator:");
		Iterator<Map.Entry<Integer, String>> itr = students.entrySet().iterator();
		while (itr.hasNext()) {

			Map.Entry<Integer, String> entry = itr.next();
			System.out.println(entry.getKey() + " " + entry.getValue());
		}
	}
}

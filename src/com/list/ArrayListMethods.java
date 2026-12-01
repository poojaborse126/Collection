package com.list;

import java.util.ArrayList;

public class ArrayListMethods {
	public static void main(String[] args) {
		ArrayList<String> students = new ArrayList<>();
		// Adding elements
		students.add("Rahul");
		students.add("Priya");
		students.add("Amit");
		System.out.println(students);

		// Adding element at specific index
		students.add(1, "Sneha");
		System.out.println(students);
		// Accessing element
		System.out.println(students.get(0));

		// Updating element
		students.set(0, "Rohit");
		System.out.println(students);

		// Removing element
		students.remove("Amit");
		System.out.println(students);

		// Checking element
		System.out.println(students.contains("Priya"));

		// Finding size
		System.out.println(students.size());

		// Checking empty
		System.out.println(students.isEmpty());
	}
}

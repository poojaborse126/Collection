package com.map;

import java.util.TreeMap;

public class TreeMapDemo {
	public static void main(String[] args) {
		TreeMap<Integer, String> students = new TreeMap<>();
		students.put(104, "Rahul");
		students.put(102, "Priya");
		students.put(103, "Amit");
		students.put(101, "Sneha");
		System.out.println(students);
		System.out.println(students.firstKey());
		System.out.println(students.lastKey());
		System.out.println(students.lowerKey(103));
		System.out.println(students.higherKey(103));
	}
}

package com.list;

import java.util.ArrayList;

public class RemoveDuplicates {									

	public static void main(String[] args) {
		ArrayList<Integer> numbers = new ArrayList<>();
		numbers.add(10);
		numbers.add(20);
		numbers.add(10);
		numbers.add(30);
		numbers.add(20);
		numbers.add(40);

		ArrayList<Integer> unique = new ArrayList<>();
		for (int num : numbers) {
			if (!unique.contains(num)) {
				unique.add(num);
			}
		}
		System.out.println(unique);
	}
}

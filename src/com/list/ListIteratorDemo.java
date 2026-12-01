package com.list;

import java.util.ArrayList;
import java.util.ListIterator;

public class ListIteratorDemo {
	public static void main(String[] args) {
		ArrayList<String> names = new ArrayList<>();
		names.add("Rahul");
		names.add("Priya");
		names.add("Amit");
		ListIterator<String> itr = names.listIterator();

		System.out.println("Forward Direction");
		while (itr.hasNext()) {
			System.out.println(itr.next());
		}
	}
}

package com.list;

import java.util.LinkedList;

public class LinkedListDemo {

	public static void main(String[] args) {
		LinkedList<String> ll = new LinkedList<String>();
		
		ll.add("Pooja");
		ll.add("Radha");
		ll.add("aaru");
		ll.add("null");
		ll.add("Raj");
		ll.add("null");

		
		System.out.println(ll);
		
		ll.addFirst("Sanvi");
		System.out.println(ll);
		
		System.out.println(ll.contains("Raj"));
		
		//ll.get(5);          //IndexOutOfBoundsException
		
		System.out.println(ll.get(3));
		
		System.out.println(ll.size());
	}
}

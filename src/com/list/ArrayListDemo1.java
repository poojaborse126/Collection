package com.list;

import java.util.ArrayList;

public class ArrayListDemo1 {

	public static void main(String[] args) {
		
		ArrayList<Integer> al = new ArrayList<Integer>();
		
		al.add(10);
		al.add(20);
		al.add(30);
		al.add(20);
		
		System.out.println(al);
		
		al.add(1, 15);
		System.out.println(al);

		System.out.println(al.get(2));
		System.out.println(al.getFirst());
		System.out.println(al.getLast());
		
		
		System.out.println(al.set(0, 11) +" " +al);

		System.out.println(al.remove(1) + " " +al);
		
		System.out.println(al.contains(11));
		System.out.println(al.size());
		System.out.println(al.isEmpty());
		System.out.println(al.indexOf(20));
		System.out.println(al.lastIndexOf(11));
	}
}

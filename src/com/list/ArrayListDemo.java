package com.list;

import java.util.ArrayList;

public class ArrayListDemo {

	public static void main(String[] args) {
		ArrayList al = new ArrayList();
		
		al.add(10);
		al.add("Pooja");
		al.add(11.2);
		al.add(null);
		al.add('A');
		
		System.out.println(al);
	}
}

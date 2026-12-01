package com.list;

import java.util.Vector;

public class VectorDemo {

	public static void main(String[] args) {
		Vector<Integer> v = new Vector<Integer>();
		
		v.add(11);
		v.add(12);
		v.add(13);
		v.add(14);
		v.add(15);
		
		System.out.println(v);
		
		System.out.println(v.capacity());
		System.out.println(v.hashCode());
		
		System.out.println(v.indexOf(14));
		
	}
}

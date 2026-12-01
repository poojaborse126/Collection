package com.set;

import java.util.HashSet;
import java.util.LinkedHashSet;

public class HashSetDemo {

	public static void main(String[] args) {
		
		HashSet<Integer> hs = new HashSet<Integer>();
		
		hs.add(10);
		hs.add(20);
		hs.add(30);
		hs.add(40);
		hs.add(10);
		
		System.out.println(hs);
		System.out.println(hs.add(30));  //print false
		System.out.println(hs.contains(20));
		System.out.println(hs.isEmpty());
		System.out.println(".........................................");
		
		LinkedHashSet<String> lh = new LinkedHashSet<String>();
		lh.add("Neha");
		lh.add("Priya");
		lh.add("Smith");
		
		System.out.println(lh);
		lh.addFirst("Pooja");
		lh.addLast("Aaru");
		
		
		System.out.println(lh);
		System.out.println(lh.getFirst());
		System.out.println(lh.spliterator());
		
	}
}

package com.map;

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.TreeMap;

public class HashMapDemo {

	public static void main(String[] args) {
		HashMap<Integer, String> hm = new HashMap<Integer, String>();
		
		hm.put(1, "Pooja");
		hm.put(2, "Riya");
		hm.put(3, "Kiya");
		
		System.out.println(hm.containsKey(2));
		System.out.println(hm.entrySet());
		System.out.println(hm.getOrDefault(hm, "Not Found"));
		System.out.println(hm.putIfAbsent(4, null));
		System.out.println(hm.size());
		
		
		System.out.println("........LinkedHashMap........");
		
		LinkedHashMap<Integer, Integer> lh = new LinkedHashMap<Integer, Integer>();
		lh.put(1, 21);
		lh.put(2, 31);
		lh.put(3, 41);
		
		System.out.println(lh);
		System.out.println(lh.get(4));
		System.out.println(lh.putFirst(1, null));
		
		System.out.println("........TreeMap............");
		TreeMap<Integer, String> tm = new TreeMap<Integer, String>();
		
		tm.put(1, "Jeet");
		tm.put(2, "Raj");
		tm.put(3, "Payal");
	
		System.out.println(tm);
		System.out.println(tm.descendingKeySet());
		System.out.println(tm.remove(2));
		
		
	}
}

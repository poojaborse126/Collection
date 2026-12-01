package com.list;

import java.util.Iterator;
import java.util.LinkedList;

public class LinkedListIteration {
	 public static void main(String[] args) { 
	        LinkedList<String> names = new LinkedList<>(); 
	 
	 
	        names.add("Rahul"); 
	        names.add("Priya"); 
	        names.add("Amit"); 
	        names.add("Sneha"); 
	 
	        // 1. Simple For Loop 
	        System.out.println("Simple For Loop:"); 
	        for (int i = 0; i < names.size(); i++) { 
	            System.out.println(names.get(i)); 
	        } 
	 
	        // 2. Enhanced For Loop 
	        System.out.println("\nEnhanced For Loop:"); 
	        for (String name : names) { 
	            System.out.println(name); 
	        } 
	 
	        // 3. Iterator 
	        System.out.println("\nIterator:"); 
	        Iterator<String> itr = names.iterator(); 
	        while (itr.hasNext()) { 
	            System.out.println(itr.next()); 
	        } 
	    } 
}

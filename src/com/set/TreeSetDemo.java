package com.set;

import java.util.TreeSet;

public class TreeSetDemo {

	public static void main(String[] args) {
		TreeSet<Integer> ts = new TreeSet<Integer>();
		ts.add(11);
		ts.add(31);
		ts.add(21);
		ts.add(41);
		ts.add(51);
		
		System.out.println(ts);
		System.out.println(ts.first());
		System.out.println(ts.last());
		System.out.println("first:" +ts.pollFirst() +   "   "+ "Last:" + ts.pollLast());
		System.out.println("Higher:" +ts.higher(13) +   "   "+ "Lower:" + ts.lower(34));
		System.out.println("ceiling: "+ts.ceiling(40));
		System.out.println("Floor:" +ts.floor(34));

	}
}

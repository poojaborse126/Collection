package com.list;

import java.util.Enumeration;
import java.util.Vector;

public class EnumerationDemo {
	public static void main(String[] args) { 
        Vector<String> names = new Vector<>(); 
        names.add("Rahul"); 
        names.add("Priya"); 
        names.add("Amit"); 
 
        Enumeration<String> e = names.elements(); 
        while (e.hasMoreElements()) { 
            System.out.println(e.nextElement()); 
        } 
    }
}

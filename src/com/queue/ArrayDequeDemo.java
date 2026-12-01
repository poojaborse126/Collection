package com.queue;

import java.util.ArrayDeque;

public class ArrayDequeDemo {
	public static void main(String[] args) {
		ArrayDeque<Integer> deque = new ArrayDeque<>();
		deque.addFirst(10);
		deque.addLast(20);
		deque.addLast(30);
		System.out.println(deque);
		System.out.println(deque.removeFirst());
		System.out.println(deque.removeLast());
		System.out.println(deque);
	}
}

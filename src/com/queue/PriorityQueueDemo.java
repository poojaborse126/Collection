package com.queue;

import java.util.PriorityQueue;

public class PriorityQueueDemo {
	public static void main(String[] args) {
		PriorityQueue<Integer> queue = new PriorityQueue<>();
		queue.add(50);
		queue.add(10);
		queue.add(40);
		queue.add(20);
		queue.add(30);
		System.out.println(queue);
		System.out.println("Head: " + queue.peek());
		System.out.println("Removed: " + queue.poll());
		System.out.println("Removed: " + queue.poll());

		System.out.println(queue);
	}
}

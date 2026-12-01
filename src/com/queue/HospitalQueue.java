package com.queue;

import java.util.PriorityQueue;

public class HospitalQueue {
	public static void main(String[] args) {
		PriorityQueue<Integer> patients = new PriorityQueue<>();
		// Smaller number means higher medical priority
		patients.add(3);
		patients.add(1);
		patients.add(4);
		patients.add(2);
		while (!patients.isEmpty()) {
			int priority = patients.poll();
			System.out.println("Processing patient priority: " + priority);
		}
	}
}

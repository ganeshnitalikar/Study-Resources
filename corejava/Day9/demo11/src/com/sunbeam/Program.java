package com.sunbeam;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.LinkedList;
import java.util.Queue;

public class Program {

	public static void main1(String[] args) {
		//Deque as a stack 
		Deque<Integer> q = new ArrayDeque<>();
		//Deque<Integer> q = new LinkedList<>(); 
		q.offerFirst(10);
		q.offerFirst(20);
		q.offerFirst(30);
		q.offerFirst(40);
		while(!q.isEmpty()) {
			Integer ele = q.pollFirst(); 
			System.out.println("Popped ele : " + ele);
		}
		
	}
	public static void main(String[] args) {
		//Deque as Queue 
		Deque<Integer> q = new ArrayDeque<>(); 
		q.offerLast(10);
		q.offerLast(20);
		q.offerLast(30);
		q.offerLast(40);
		
		while(!q.isEmpty()) {
			Integer ele = q.pollFirst(); 
			System.out.println("Popped ele : "+ele);
		}
		
	}

}

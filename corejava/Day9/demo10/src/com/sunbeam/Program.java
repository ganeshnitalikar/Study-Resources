package com.sunbeam;

import java.util.ArrayDeque;
import java.util.LinkedList;
import java.util.Queue;

public class Program {

	public static void main1(String[] args) {
		//Queue<String> q = new ArrayDeque<String>();
		Queue<String> q = new LinkedList<>(); 
		q.offer("one");
		q.offer("two"); 
		q.offer("three"); 
		q.offer("four"); 
		
		System.out.println("First element : "+q.peek());
		while(!q.isEmpty()) {
			String ele = q.poll(); 
			System.out.println("popped ele : "+ele);
		}
		System.out.println("popped element from empty queue : "+q.poll());
	}
	public static void main(String[] args) {
		Queue<String> q = new ArrayDeque<String>( ); 
		q.add("one"); 
		q.add("two"); 
		q.add("three"); 
		q.add("four");
		
		System.out.println("First element : "+q.element());
		while(!q.isEmpty()) {
			String ele = q.remove(); 
			System.out.println(ele);
		}
		System.out.println("popped element from empty queue : "+q.remove());
		
	}

}

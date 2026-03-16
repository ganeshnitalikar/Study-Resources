package com.sunbeam;

import java.util.Stack;

public class Program {

	public static void main(String[] args) {
		Stack<Integer> stk = new Stack<>(); 
		stk.push(10); 
		stk.push(20); 
		stk.push(30); 
		stk.push(40);
		
		while(!stk.isEmpty()) {
			Integer ele = stk.pop(); 
			System.out.println("Popped ele : "+ ele);
		}

	}

}

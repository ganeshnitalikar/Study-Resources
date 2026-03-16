package com.sunbeam;

import java.util.function.BinaryOperator;

//lambda expressions are referenced by functional interface reference.
//lambda arg scope is limited to lambda expression body/implementation.
public class Program {

	public static void main(String[] args) {
		//non-capturing lambda 
		BinaryOperator<Integer> op1 = (x , y) -> x + y; 
		
		//capturing lambda 
		//capturing lambda -- (are also called closure in some programming languages) 
		int z = 10; 
		// capturing lambda - captures (attach) a variable out-side the lambda implementation.
		// can capture variables that are final or effectively final.
		BinaryOperator<Integer> op2 = ( x , y) -> x + y + z; 
		//z++; // NOT OK  
		
		int a = 22 , b = 7; 
		int res = op1.apply(a, b); 
		//System.out.println("res : "+res);
		
		res = op2.apply(a, b); 
		//System.out.println("res : "+res);
		
		calc(10, 20, (x ,y) -> x * y);
		
		calc(10, 20, (x ,y) -> x * y * z);
	}
	public static void calc(int n1 , int n2 , BinaryOperator<Integer> op) {
		int r = op.apply(n1, n2); 
		System.out.println("res : "+r);
	}
}




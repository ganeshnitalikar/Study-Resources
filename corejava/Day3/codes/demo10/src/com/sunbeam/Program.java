package com.sunbeam;

public class Program {
	
	// 10 20 30 
	public static void main(String[] args) {
		int sum = 0; 
		for(int i = 0 ; i < args.length ; i++) {
			String arg = args[i]; 
			sum = sum + Integer.parseInt(arg); 
		}
		System.out.println("Sum : "+sum);
	}

}

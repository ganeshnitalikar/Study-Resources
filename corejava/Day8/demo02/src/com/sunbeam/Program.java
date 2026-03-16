package com.sunbeam; 

public class Program {
	public static <T> void swap(T a , T b) {
		T temp = a; 
		a = b; 
		b = temp; 
		System.out.println(" a " + a + " b " + b);
	}
	public static void main(String[] args) {
		//swap(10,20); // T : Integer
		
		Integer i = 11; 
		Integer j = 20; 
		//Program.swap(i, j); // T : Integer 
	
		Integer x  = 11; 
		Double  d = 11.33; 
		//swap(x,d); // T : Number 
		//Program.<Double>swap(x, d); // T : Double 
		
		String s1 = "Hello" ; 
		Integer y = 20; 
		swap(s1,y); // T : Object 
	}

}

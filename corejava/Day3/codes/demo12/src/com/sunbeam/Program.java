package com.sunbeam;

public class Program {

	public static void printArray(Object... arr) {

		for (int i = 0; i < arr.length; i++) {
			System.out.println(arr[i]);
		}

	}

	public static void main(String[] args) {
		Program.printArray(10, 11.33, "Hello");
	}

}
/* 
public class Program {
	//variable-arity method -- Java 5.0 
	public static double arraySum(double...  arr) {
		double sum  = 0.0; 
		for(int i = 0 ; i < arr.length ; i++) {
			sum = sum + arr[i]; 
		}
		return sum; 
	}
	public static void main(String[] args) {
		double r1 = Program.arraySum(1.1,2.1,3.1); 
		System.out.println("r1 : "+r1);
		
		 
		double r2 = Program.arraySum(2.1,3.1,4.1); 
		System.out.println("r2 : "+r2);
		
		double r3 = Program.arraySum(5.1,6.1,7.1); 
		System.out.println("r3 : "+r3);
 		
	}

}
*/ 
/*
public class Program {
	public static double arraySum(double[]  arr) {
		double sum  = 0.0; 
		for(int i = 0 ; i < arr.length ; i++) {
			sum = sum + arr[i]; 
		}
		return sum; 
	}
	public static void main(String[] args) {
		double[] arr1 = {1.1,2.1,3.1}; 
		double r1 = Program.arraySum(arr1); 
		System.out.println("r1 : "+r1);
		
		double[] arr2 = {2.1,3.1,4.1}; 
		double r2 = Program.arraySum(arr2); 
		System.out.println("r2 : "+r2);
		
		double r3 = Program.arraySum(new double[] {1.1,2.1,3.1}); 
		System.out.println("r3 : "+r3);
 		
	}

}
*/ 

/*
public class Program {
	public static int divide(int a, int b) {
		int r1 = a / b; 
		return r1; 
	}
	public static double divide(int a, int b) {
		double r2 = (double)a/b;  
		return r2; 
	}
	
	public static void main(String[] args) {
		int r1 = Program.divide(10, 2);
		System.out.println("res : "+r1);
		
		double r2 = Program.divide(10, 2); 
		System.out.println("res : "+r2);
		
		Program.divide(10, 2); //catching value is optional so return type is 
		//not considered 
		
		
	}

}
*/ 
/* 
public class Program {
	public static void add(int a, int b) {
		int res = a + b; 
		System.out.println("res : "+res);
	}
	public static void add(int a, int b , int c ) {
		int res = a + b + c; 
		System.out.println("res : "+res);
	}
	public static void add(int a, int b , int c , int d ) {
		int res = a + b + c + d; 
		System.out.println("res : "+res);
	}
	public static void main(String[] args) {
		Program.add(10, 20);
		Program.add(10, 20 , 30);
		Program.add(10, 20, 30 ,40);

	}

}
*/ 
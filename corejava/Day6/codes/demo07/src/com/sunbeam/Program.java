package com.sunbeam;

import java.util.Scanner;

public class Program {

	public static void main1(String[] args) {
		Scanner sc = new Scanner(System.in); 
		System.out.println("Enter the number : ");
		int number = sc.nextInt(); 
		System.out.println("Square : "+ number * number);

	}
	public static void main2(String[] args) {
		Scanner sc = new Scanner(System.in); 
		System.out.println("Enter the number : ");
		int number = sc.nextInt(); 
		System.out.println("Square : "+ number * number);
		sc.close(); 
		System.out.println("Resource closed...");
	}
	public static void main3(String[] args) {
		Scanner sc = new Scanner(System.in); 
		try {
			System.out.println("Enter the number : ");
			int number = sc.nextInt(); 
			System.out.println("Square : "+ number * number);
		}
		finally {
			sc.close(); 
			System.out.println("Resource closed...");
		}
	}
	public static void main4(String[] args) {
		//try-resource can work with any class which inherits AutoCloseable interface 
		// java 1.7 
		try(Scanner sc = new Scanner(System.in)){
			System.out.println("Enter the number : ");
			int number = sc.nextInt(); 
			System.out.println("Square : "+ number * number);
		}//sc.close() will be called automatically 
	}
	public static void main(String[] args) {
		//custom resource class 
		class MyResource implements AutoCloseable{
			public MyResource() {
				System.out.println("Resource created");
			}
			@Override
			public void close() {
				System.out.println("Resource closed..");
			}
			
		}
		try(MyResource myResource = new MyResource()){
			System.out.println("Resource used..");
		}//myResource.close(); 
	}

}

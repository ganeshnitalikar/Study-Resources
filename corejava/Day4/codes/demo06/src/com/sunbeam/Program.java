package com.sunbeam;

public class Program {
	static int number = 10;// OK (Inside the classScope) 
	public static void printNumber( ) {
		//static int number = 10; // NOT OK ( should be in class-scope)  
		number++; 
		System.out.println("number : "+number);
	}
	public static void main(String[] args) {
		Program.printNumber();
		Program.printNumber();
		Program.printNumber();

	}

}

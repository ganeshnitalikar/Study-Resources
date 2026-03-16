package com.sunbeam;
class MyClass{
	private int num1 = 10; // field init  
	private int num2;
	private int num3; 
	{
		this.num2 = 20; // object /instance init 
		System.out.println("init block - 1");
	}
	{
		this.num3 = 30; // object /instance init 
		System.out.println("init block - 2");
	}
	public MyClass() {
		System.out.println("Ctor called");
		this.num3 = 40; 
	}
	public void display( ) {
		System.out.printf("num1 : %d num2 : %d num3 : %d",num1,num2,num3);
	}
}
public class Program {
	public static void main(String[] args) {
		MyClass obj = new MyClass(); 
		obj.display();
		
	}
}

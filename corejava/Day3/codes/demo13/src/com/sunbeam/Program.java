package com.sunbeam;
class MyClass{
	private int num1 = 1111; // field initializer 
	private int num2 = 12;// field initializer
	private int num3; 
	private int num4 = 10; 
	
	// Object init / instance init -- java 5.0 
	{
		this.num1 = 1;
		System.out.println("Object init / instance init block -- 1");
	}
	// Object init / instance init -- java 5.0
	{
		this.num3 = 50;
		System.out.println("Object init / instance init block -- 2");
	}
	{
		System.out.println("Object init / instance init block -- 3");
	}
	public MyClass() {
		this.num1 = 50; 
		this.num2 = 20; 
		this.num3 = 33; 
	}
	public void display( ) {
		System.out.printf("num1 : %d num2 : %d num3 : %d num4 : %d",num1,num2,num3,num4);
	}
}
public class Program {

	public static void main(String[] args) {
		MyClass obj = new MyClass(); // 50 20 33 10    
		obj.display(); // 50 20 33 10

	}

}

package com.sunbeam;
class A{
	private int num1;
	public A() {
		// TODO Auto-generated constructor stub
	}	
	public A(int num1) {
		this.num1 = num1;
	}
}
class B extends A{
	private int num2; 
	private int num3;
	public B() {
		 
	}
	public B(int num2, int num3) {
		super(10); 
		this.num2 = num2;
		this.num3 = num3;
	}
	 
	
}
public class Program {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

	}

}

package com.sunbeam;
abstract class A{
	private int num1; 
	private int num2; 
	public A() {
		// TODO Auto-generated constructor stub
	}
	public A(int num1, int num2) {
		this.num1 = num1;
		this.num2 = num2;
	}
	public void printRecord( ) {
		System.out.printf("num1 : %d\nnum2 : %d\n",num1,num2);
	}
	
}
class B extends A{
	private int num3; 
	public B() {
		// TODO Auto-generated constructor stub
	}
	public B(int num1 , int num2 , int num3) {
		super(num1,num2);
		this.num3 = num3;
	}
	@Override
	public void printRecord() {
		super.printRecord();
		System.out.printf("num3 : %d\n",num3);
	}
}
public class Program {

	public static void main(String[] args) {
		B obj = new B(10,20,30);
		obj.printRecord();
		

	}

}

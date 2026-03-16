package com.sunbeam;
class Test{
	private int num1; 
	private int num2;
	private static int num3 = 10;
	public Test() {
		// TODO Auto-generated constructor stub
	}
	public Test(int num1, int num2) {
		this.num1 = num1;
		this.num2 = num2;
	}
	
	public int getNum1() {
		return num1;
	}
	public void setNum1(int num1) {
		this.num1 = num1;
	}
	public int getNum2() {
		return num2;
	}
	public void setNum2(int num2) {
		this.num2 = num2;
	}
	public static int getNum3() {
		return num3;
	}
	public static void setNum3(int num3) {
		Test.num3 = num3;
	}

	static {
		num3 = 20;
		System.out.println("static block -- 1");
	}
	static {
		num3 = 30; 
		System.out.println("static block -- 2");
	}
	public void display( ) {
		System.out.printf("num1 : %d num2 : %d num3 : %d",num1,num2,Test.num3);
	}
	
}
public class Program {

	public static void main(String[] args) {
		Test t1 = new Test(10, 20); 
		t1.display();

	}

}

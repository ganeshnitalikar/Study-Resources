package com.sunbeam;
interface A{
	int num1 = 10; 
	int num2 = 20; 
	int num6 = 60; 
}
interface B{
	int num3 = 30; 
	int num4 = 40; 
	int num6 = 60; 
}
interface C extends A , B{
	int num5 = 50;
	int num6 = 70; 
	
}
public class Program {
	
	public static void main(String[] args) {
		System.out.println("num1 : "+C.num1);
		System.out.println("num2 : "+C.num2);
		System.out.println("num3 : "+C.num3);
		System.out.println("num4 : "+C.num4);
		System.out.println("num5 : "+C.num5);
		System.out.println("num5 : "+C.num6);
	}
	public static void main2(String[] args) {
		System.out.println("num3 : "+B.num3);
		System.out.println("num4 : "+B.num4);
	}
	public static void main1(String[] args) {
		System.out.println("num1 : " + A.num1);
		System.out.println("num2 : " + A.num2);

	}

}

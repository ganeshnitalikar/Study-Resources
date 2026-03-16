package com.sunbeam;

import java.util.Scanner;

abstract class Shape{
	protected float area; 
	public Shape() {
		// TODO Auto-generated constructor stub
	}
	public abstract void acceptRecord( ); 
	public abstract void calculateArea( ); 
	public final void printRecord( ) {
		System.out.println("Area : "+area);
	}
}
final class Rectangle extends Shape{
	private float length; 
	private float breadth;
	public Rectangle() {
		// TODO Auto-generated constructor stub
	}
	@Override
	public final void acceptRecord() {
		Scanner sc = new Scanner(System.in); 
		System.out.print("Length : ");
		length = sc.nextFloat(); 
		System.out.print("Breadth : ");
		breadth = sc.nextFloat();  
	}
	@Override
	public final void calculateArea() {
		this.area = this.length * this.breadth; 
	}
	
}
final class Circle extends Shape{
	private float radius; 
	public Circle() {
		// TODO Auto-generated constructor stub
	}
	@Override
	public final void acceptRecord() {
		Scanner sc = new Scanner(System.in); 
		System.out.print("Radius : ");
		radius = sc.nextFloat(); 
	}
	@Override
	public final void calculateArea() {
		this.area = (float) (Math.PI * this.radius * this.radius);  
	}
}
public class Program {
	public static int menulist( ) {
		Scanner sc = new Scanner(System.in); 
		System.out.println("0.Exit");
		System.out.println("1.Rectangle");
		System.out.println("2.Circle");
		System.out.print("Enter the choice : ");
		return sc.nextInt(); 
	}
	public static void main(String[] args) {
		int choice; 
		while((choice = menulist())!=0) {
			Shape shape = null; 
			switch (choice) {
			case 1:
				shape = new Rectangle(); // upcasting 
				break;
			case 2: 
				shape = new Circle(); // upcasting 
			}
			if(shape!=null) {
				shape.acceptRecord(); // dynamic method dispatch 
				shape.calculateArea();// dynamic method dispatch
				shape.printRecord();
			}
		}

	}

}






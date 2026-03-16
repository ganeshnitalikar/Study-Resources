package com.sunbeam;

import java.util.Scanner;

class Shape{ 
	protected float area; 
	public Shape() {
		// TODO Auto-generated constructor stub
	}
	public void calculateArea( ) {
		//TODO 
	}
	public float getArea() {
		return area;
	}
}
class Rectangle extends Shape{
	private float length; 
	private float breadth;
	public Rectangle() {
		// TODO Auto-generated constructor stub
	}
	public void setLength(float length) {
		this.length = length;
	}
	public void setBreadth(float breadth) {
		this.breadth = breadth;
	}
	@Override
	public void calculateArea() {
		this.area = this.length * this.breadth; 
	}
}
class Circle extends Shape{
	private float radius; 
	public Circle() {
		// TODO Auto-generated constructor stub
	}
	public void setRadius(float radius) {
		this.radius = radius;
	}
	@Override
	public void calculateArea() {
		this.area = (float) (Math.PI * this.radius * this.radius); 
	}
}
public class Program {
	private static Scanner sc = new Scanner(System.in); 
	public static int menuList( ) {
		System.out.println("0.Exit");
		System.out.println("1.Rectangle");
		System.out.println("2.Circle");
		System.out.print("3.Enter the choice : ");
		return sc.nextInt(); 
	}
	public static void acceptRecord(Shape shape) {
		if(shape instanceof Rectangle) {
			Rectangle rect = (Rectangle) shape; // dowcasting 
			float length , breadth; 
			
			System.out.print("Length : ");
			length = sc.nextFloat(); 
			rect.setLength(length);
			
			System.out.print("Breadth : ");
			breadth = sc.nextFloat(); 
			rect.setBreadth(breadth);
		}
		else if(shape instanceof Circle) {
			Circle c = (Circle) shape; //downcasting 
			float rad; 
			System.out.print("rad : ");
			rad = sc.nextFloat(); 
			c.setRadius(rad);
		}
		else 
			System.out.println("Invalid shape");
	}
	public static void printRecord(Shape shape) {
		System.out.println("Area : "+shape.getArea());  
	}
	public static void main(String[] args) {
		int choice; 
		while((choice = menuList())!=0) {
			Shape shape = null; 
			switch (choice) {
			case 1:
				shape = new Rectangle(); //upcasting 
				break;
			case 2: 
				shape = new Circle(); // upcasting 
			}
			if(shape!=null) {
				Program.acceptRecord(shape);
				shape.calculateArea(); // dynamic method dispatch 
				Program.printRecord(shape);
			}
		}

	}

}

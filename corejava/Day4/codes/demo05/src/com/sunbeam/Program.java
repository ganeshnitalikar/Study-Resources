package com.sunbeam;
import static com.sunbeam.Chair.setPrice; 
import static com.sunbeam.Chair.getPrice; 
import static java.lang.Math.*; 

public class Program {
	public static double calcArea(double r) {
		//return Math.PI * r * r;
		return PI * r * r;
	}
	public static void main(String[] args) {
		Chair c1 = new Chair(10, 20); 
		c1.display();
		//Chair.price = 1000; // private members are not accessible outside the class 
		
		//Chair.setPrice(1000);
		setPrice(1000);
		
		//System.out.println("Updated price : "+Chair.getPrice());
		System.out.println("Updated price : "+getPrice());
		
		double rad = 6.1; 
		//double area = Program.calcArea(rad);
		double area = calcArea(rad);
		System.out.println("Area : "+area);
	}

}



package com.sunbeam;

public class Program {

	public static void main(String[] args) {
		Shape rect = new Rectangle(10.0, 2.0); 
		System.out.println("Area : "+rect.calcArea());
		System.out.println("Peri : "+rect.calcPeri());
		
		Shape cir = new Circle(3.1); 
		System.out.println("Area : "+cir.calcArea());
		System.out.println("Peri : "+cir.calcPeri());
		
		Shape sq = new Square(3.1); 
		System.out.println("Area : "+sq.calcArea());
		System.out.println("Peri : "+sq.calcPeri());

	}

}

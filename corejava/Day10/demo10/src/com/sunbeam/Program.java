package com.sunbeam;

public class Program {
	
	public static void main(String[] args) {
		Shape[] arr = {
			new Rectangle(10.0, 2.0),
			new Circle(3.1),
			new Square(4.1)
		}; 
		//double totalArea = Shapes.calcTotalArea(arr);
		double totalArea = Shape.calcTotalArea(arr);
		//System.out.println("TotalArea : "+totalArea);
		for(int i = 0 ; i < arr.length ; i++) {
			System.out.println(arr[i].calcPeri());
		}
	}

}

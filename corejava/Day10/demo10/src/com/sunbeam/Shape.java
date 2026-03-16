package com.sunbeam;

@FunctionalInterface
public interface Shape {
	//double f1( ); 
	/*public static final*/double PI = 3.14; 
	/*public abstract*/double calcArea( ); //SAM 
	public static double calcTotalArea(Shape[] arr) {
		double total = 0.0; 
		for(int i = 0 ; i < arr.length ; i++) {
			total = total + arr[i].calcArea(); 
		}
		return total; 
	}
	default double calcPeri( ) {
		return 0.0; 
	}
}
/*
class Shapes{
	public static double calcTotalArea(Shape[] arr) {
		double total = 0.0; 
		for(int i = 0 ; i < arr.length ; i++) {
			total = total + arr[i].calcArea(); 
		}
		return total; 
	}
}*/ 

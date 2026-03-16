package com.sunbeam;
/* final field can be initialized using field initializer, obj initializer, or constructor.
 * Once initialized, it cannot be modified again.
 * However, final fields must be initialized (in any of the above options). 
 * If not, compiler raise error.
 */ 
class Circle{
	private double radius; 
	private final double PI = 3.14;  // field init 
	{
		//PI = 3.14; // already init in field init  
	}
	
	public Circle(double radius) {
		this.radius = radius;
	}
	public Circle() {
		//PI = 3.14; // already init in field init 
	}
	
	public double getRadius() {
		return radius;
	}
	public void setRadius(double radius) {
		this.radius = radius;
	}
	public double getPI() {
		return PI;
	}
	public double calcArea( ) {
		return PI * this.radius * this.radius; 
	}
	public double calcPeri( ) {
		return 2 * PI * this.radius; 
	}
}
public class Program {

	public static void main(String[] args) {
		Circle c1 = new Circle(3.1); 
		System.out.println("Area : "+c1.calcArea());
		System.out.println("Peri : "+c1.calcPeri());
		
		double r = 5.1; 
		final Circle c2 = new Circle(6.1); 
		c2.setRadius(r);// OK 
		
		//c2 = null; // NOT OK 
		System.out.println("Area : "+c2.calcArea());
		System.out.println("Peri : "+c2.calcPeri());
		
		final int a = 10; // final variable init 
		//a = 20; // final variable once init cannot be changed  
	}

}

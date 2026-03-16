package com.sunbeam;
class Chair{
	private int height; // instance variable 
	private int weight; // instance variable 
	private static int price = 500; // field init // class-level variable 
	public Chair() {
		// TODO Auto-generated constructor stub
	}
	public Chair(int height, int weight) {
		this.height = height;
		this.weight = weight;
	}
	
	public int getHeight() {
		return height;
	}
	public void setHeight(int height) {
		this.height = height;
	}
	public int getWeight() {
		return weight;
	}
	public void setWeight(int weight) {
		this.weight = weight;
	}
	public static int getPrice() {
		return price;
	}
	public static void setPrice(int price) {
		Chair.price = price;
	}
	public void display( ) {
		System.out.printf("\nHeight : %d weight : %d",height,weight);
		//System.out.printf("Price : "+this.price);// Misleading -- not readable
		System.out.printf("Price : "+Chair.price);// OK 
	}
	
}
public class Program {

	public static void main(String[] args) {
		Chair c1 = new Chair(10, 20); 
		Chair c2 = new Chair(30, 40); 
		c1.display();
		c2.display();
		
		Chair.setPrice(1000);
		c1.display();
		c2.display();
		System.out.println();
		
		System.out.println("Updated Price : "+Chair.getPrice());
		
	}

}

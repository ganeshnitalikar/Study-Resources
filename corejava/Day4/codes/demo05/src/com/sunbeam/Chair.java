package com.sunbeam;

public class Chair {
	private int height; 
	private int weight;
	private static int price;   
	
	public Chair() {
		// TODO Auto-generated constructor stub
	}
	
	public Chair(int height, int weight) {
		super();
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

	static { // static block 
		price = 500; 
		System.out.println("static block -- 1");
	}
	static { // static block 
		price = 800; 
		System.out.println("static block -- 2");
	}
	static {
		System.out.println("static block -- 3");
	}
	public void display( ) {
		System.out.printf("height : %d weight : %d price : %d",height,weight,Chair.price);
	}
}

package com.sunbeam;

public class Program {

	public static void main(String[] args) {
		Date dt1 = new Date(1, 1, 2000); 
		System.out.println("toString() : "+dt1.toString());
		//d1 = com.sunbeam.Date@3d012ddd <-- when not overridden
		// Object.toString() returns class name @ hashcode in hex

	}

}

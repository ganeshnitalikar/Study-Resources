package com.sunbeam;

public class Program {

	public static void main(String[] args) {
		//Human[] arr = new Human[4]; 
		
//		arr[0] = new Human(31, 76, 172); 
//		arr[1] = new Human(32, 77, 173); 
//		arr[2] = new Human(33, 78, 174); 
//		arr[3] = new Human(34, 79, 175); 
		
		Human[] arr = {
			new Human(31, 56, 172),
			new Human(31, 57, 173),
			new Human(31, 58, 174),
			new Human(31, 59, 175)
		}; 
		
		
		for(int i = 0 ; i < arr.length ; i++) {
			arr[i].display();
		}

	}

}

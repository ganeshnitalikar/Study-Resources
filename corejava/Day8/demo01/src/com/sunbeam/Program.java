package com.sunbeam;

public class Program {
	// generic method using java.lang.Object -- till Java 1.4)
	public static void printObjectArray(Object[] arr) {
		for(int i = 0 ; i < arr.length ; i++) {
			Integer ele = (Integer) arr[i]; //if ele is not an Integer it will throw ClassCastException
			System.out.println(arr[i]);
		}
	}
	//generic method using generic type param -- since Java 5.0
	public static <T> void printTypeArray(T[] arr) {
		for(int i = 0 ; i < arr.length ; i++) {
			T ele = arr[i]; 
			System.out.println(arr[i]);
		}
	}
	//generic method using bounded generic type param -- since Java 5.0
	public static <T extends Number> void printNumberArray(T[] arr) {
		for(int i = 0 ; i < arr.length ; i++) {
			T ele = arr[i]; 
			System.out.println(arr[i]);
		}
	}
	public static void main(String[] args) {
		/*
			Object[] arr1 = { 11 , 22 , "33" , 44 , 55}; 
			printObjectArray(arr1);
			
			//String[] arr2 = { "Nilesh", "Aditya" , "Aditya" , "Ketan" }; 
			//printObjectArray(arr2);
		*/
		/*
		Integer[] arr1 = { 11 , 22 , 33 , 44 , 55}; 
		//printTypeArray(arr1); // T : Integer  
		
		String[] arr2 = { "Nilesh", "Aditya" , "Sagar" , "Ketan" }; 
		//printTypeArray(arr2); // T : String
		
		Double[] arr3 = { 11.33 , 22.33 , 33.33 , 44.44 , 55.55};
		//printTypeArray(arr3); // T : Double
		Program.<Double>printTypeArray(arr3);*/
		
		Integer[] arr1 = { 11 , 22 , 33 , 44 , 55}; 
		//printNumberArray(arr1); // T : Integer   
		
		String[] arr2 = { "Nilesh", "Aditya" , "Sagar" , "Ketan" }; 
		//printNumberArray(arr2); // NOT OK 
		
		Double[] arr3 = { 11.33 , 22.33 , 33.33 , 44.44 , 55.55};
		Program.<Double>printNumberArray(arr3);
	}

}

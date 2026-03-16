package com.sunbeam;
/*
java.util.Arrays class contains lot of helper methods to perform operations on arrays.
All these methods are static methods -- called directly on classname.
Example:
	toString()
	sort()
	binarySearch()

https://docs.oracle.com/javase/8/docs/api/java/util/Arrays.html
import java.util.Arrays;
*/ 

public class Program {

	public static void main(String[] args) {
		int[] arr = {44 , 5 , 2 , 3 , 32 }; 
		
		System.out.println("toString() : "+ Arrays.toString(arr));
		
		Arrays.sort(arr);
		
		System.out.println("toString() : "+ Arrays.toString(arr));
		
		int key = Arrays.binarySearch(arr, 32); 
		System.out.println("Key : "+key);
	}

}

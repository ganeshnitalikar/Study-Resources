package com.sunbeam;

import java.util.Scanner;

public class Program {
	public static void main(String[] args) {
		int[] arr1 = new int[3];
		
		int[] arr2 = new int[] {10,20,30};
		
		int[] arr3 = {10,20,30};
		
		/* 
		for(int i = 0 ; i < arr3.length ; i++) {
			System.out.println(arr3[i]);
		}*/ 
		double[] arr = new double[3]; 
		System.out.println("Enter the elements : ");
		Scanner sc = new Scanner(System.in); 
		for(int i = 0 ; i < arr.length ; i++) {
			arr[i] = sc.nextDouble(); 
		}
		double total = Program.arraySum(arr); 
		System.out.println("sum : "+total);
	}
	public static double arraySum(double[] arr) {
		double sum = 0.0; 
		for(int i = 0 ; i < arr.length ; i++) {
			sum  = sum + arr[i];  
		}
		return sum; 
	}
}







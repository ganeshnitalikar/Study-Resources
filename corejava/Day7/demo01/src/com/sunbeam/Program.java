package com.sunbeam;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Program {
	
	/*
	//Handing the problems -- Programmatically 
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in); 
		System.out.print("Enter the numerator : ");
		int num = sc.nextInt(); 
		System.out.print("Enter the denominator : ");
		int den = sc.nextInt(); 
		if(den!=0) {
			int res  = num / den; 
			System.out.println("res : " + res);
		}
		else 
			System.out.println("Divide by zero");
	}*/ 
	
	/*
	//Handing the problems -- Programmatically
	  //not acceptable in all scenerios 
	public static int divide(int num , int den) {
		if(den==0) {
			System.out.println("Divide by zero");
			System.exit(0);
		}
		int res = num / den; 
		return res; 
	}
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in); 
		System.out.print("Enter the numerator : ");
		int num = sc.nextInt(); //10
		System.out.print("Enter the denominator : ");
		int den = sc.nextInt(); //0
		int res = divide(num , den); 
		System.out.print("Res  : " + res); 
	}*/ 
	
	
	/*
	// Detect the problem and throw the problem  
	public static int divide(int num , int den) {
		if(den==0) {
			throw new RuntimeException("Divide by zero"); 
		}
		int res = num / den; 
		return res; 
	}
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in); 
		System.out.print("Enter the numerator : ");
		int num = sc.nextInt(); 
		System.out.print("Enter the denominator : ");
		int den = sc.nextInt(); 
		try {
			int res = divide(num,den); 
			System.out.println("res : " + res);
		}
		catch (RuntimeException e) {
			System.out.println("Divide by zero");
		}
	}*/
	/*
	// Detect the problem and throw the problem  
	public static int divide(int num, int den) {
		int res = num / den;// division may throw Arithmetic Exception 
		return res;
	}
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		try {
			System.out.print("Enter the numerator : ");
			int num = sc.nextInt();
			System.out.print("Enter the denominator : ");
			int den = sc.nextInt();
			int res = divide(num, den);
			System.out.println("res : " + res);
		} catch (InputMismatchException e) {
			System.out.println("Invalid Input");
		}
		catch (ArithmeticException e) {
			System.out.println("Divide by zero");
		}
	}*/ 
	
	/*
    // Detect the problem and throw the problem  
	public static int divide(int num, int den) {
		int res = num / den;// division may throw Arithmetic Exception
		return res;
	}

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		try {
			System.out.print("Enter the numerator : ");
			int num = sc.nextInt();
			System.out.print("Enter the denominator : ");
			int den = sc.nextInt();
			int res = divide(num, den);
			System.out.println("res : " + res);
			// sc.close(); // if exception occurs this line will not execute
		} catch (InputMismatchException | ArithmeticException e) {
			System.out.println("Invalid Input");
		} finally {
			sc.close(); // irrespective of exception close() will get executed
			// alternate -- try-resource
		}

	}*/
	
	 // Detect the problem and throw the problem as checked exception   
		public static int divide(int num, int den) throws Exception {
			int res = num / den;// division may throw Arithmetic Exception
			return res;
		}

		public static void main(String[] args) {
			Scanner sc = new Scanner(System.in);
			try {
				System.out.print("Enter the numerator : ");
				int num = sc.nextInt();
				System.out.print("Enter the denominator : ");
				int den = sc.nextInt();
				int res = divide(num, den);
				System.out.println("res : " + res);
			}
			catch (Exception e) {
				System.out.println("Divide by zero");
			}
			

		}

}

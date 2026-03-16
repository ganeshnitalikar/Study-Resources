package com.sunbeam;

import java.util.Scanner;

enum Shapes{ 
	EXIT,RECTANGLE,CIRCLE,SQUARE 
}
public class Program {
	public static Shapes menuList( ) throws ArrayIndexOutOfBoundsException {
		Scanner sc = new Scanner(System.in); 
		for(Shapes s : Shapes.values()) {
			System.out.println(s.ordinal() + "." + s.name());
		}
		System.out.print("Enter the choice : ");
		return Shapes.values()[sc.nextInt()]; 
	}
	public static void main(String[] args) {
		Shapes choice;
		while((choice = menuList())!=Shapes.EXIT) {
			switch (choice) {
			case EXIT:
				System.out.println("EXIT");
				break;
			case RECTANGLE: 
				System.out.println("RECTANGLE");
				break;
			case CIRCLE: 
				System.out.println("CIRCLE");
				break; 
			case SQUARE: 
				System.out.println("SQUARE");
			default:
				break;
			}
		}

	}

}

package com.sunbeam;

public class Program {

	public static void main(String[] args) throws Throwable {
		Person p1 = new Person("Nilesh", 172, 67,new Date(1, 1, 2020)); 
		Person p2 = (Person) p1.clone();  
		
		System.out.println(p1.toString()); // 1 - 1 - 2020 
		System.out.println(p2.toString());// 1 - 1 - 2020
		
		p1.getBirth().setDay(1);
		p1.getBirth().setMonth(1);
		p1.getBirth().setYear(2024);
		
		System.out.println();
		
		System.out.println(p1.toString()); // 1 - 1 - 2024
		System.out.println(p2.toString()); // 1 - 1 - 2020 

	}

}

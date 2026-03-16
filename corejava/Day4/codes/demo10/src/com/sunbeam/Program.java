package com.sunbeam;

public class Program {

	public static void main(String[] args) {
		//Person p = new Person(); 
		//p.display();
		
		//Person p2 = new Person("Nilesh", 32); 
		//p2.display();
		
		//Student s1 = new Student(); 
		//s1.display();
		
		Student s2 = new Student("Nilesh", 31, 1, "MCS", 78); 
		//s2.display();
		System.out.println("Name : "+s2.getName());
		System.out.println("Age : "+s2.getAge());
		System.out.println("roll : "+s2.getRoll());
		System.out.println("Course : "+s2.getCourse());
		System.out.println("Marks : "+s2.getMarks());
	}

}

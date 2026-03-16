package com.sunbeam;
class Person{
	//TODO
}
class Employee extends Person{
	//TODO
}
class Manager extends Employee{
	//TODO
}
public class Program {

	public static void main(String[] args) {
		/*
			Person p = new Person(); 
			boolean flag = p instanceof Person; 
			System.out.println("res : "+flag);// True 
		*/
		/*
			Person p = new Employee(); 
			boolean flag = p instanceof Person; 
			System.out.println("res : "+flag);// True 
		*/
		/*
			Person p = new Manager(); 
			boolean flag = p instanceof Person; 
			System.out.println("res : "+flag);// True 
		*/
		/*
			Person p = new Manager(); 
			boolean flag = p instanceof Employee; 
			System.out.println("res : "+flag);// True 
		*/
		/*
		Employee e = new Employee();  
		boolean flag = e instanceof Manager;  
		System.out.println("res : "+flag);// false  
		*/
		
		/*
		Manager e = new Manager();  
		boolean flag = e instanceof Person;  
		System.out.println("res : "+flag);// True
		*/
		
		/*
		Employee e = new Manager();  
		boolean flag = e instanceof Employee;  
		System.out.println("res : "+flag);// True
		*/
		
		/*
		Person p = new Person();  
		boolean flag = p instanceof Manager;  
		System.out.println("res : "+flag);// False
		*/ 
		
		Person p = new Person();  
		boolean flag = p instanceof Object;  
		System.out.println("res : "+flag);// True
	}

}







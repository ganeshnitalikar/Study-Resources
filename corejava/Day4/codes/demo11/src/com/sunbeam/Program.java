package com.sunbeam;
class Person{
	private String name; 
	private int age; 
	public Person() {
		// TODO Auto-generated constructor stub
	}
	public Person(String name, int age) {
		this.name = name;
		this.age = age;
	}
	public void printRecord( ) {
		System.out.printf("Name : %s\nAge : %d",name,age); 
	}
	
}
class Employee{
	private String name; 
	private int age; 
	private int empid; 
	private double salary; 
	public Employee() {
		// TODO Auto-generated constructor stub
	}
	public Employee(String name, int age, int empid, double salary) {
		this.name = name;
		this.age = age;
		this.empid = empid;
		this.salary = salary;
	}
	public void displayRecord( ) {
		System.out.printf("Name : %s\nAge : %d\nEmpid : %d\nsalary : %.2f",name,age,empid,salary);
	}
	
}
public class Program {

	public static void main(String[] args) {
		Employee emp = new Employee("Nilesh", 31, 1, 1000.00); 
		emp.displayRecord();
	}
	public static void main1(String[] args) {
		Person p = new Person("Nilesh", 31); 
		p.printRecord();

	}

}

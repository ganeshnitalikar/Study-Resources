package com.sunbeam;
class Person{
	String name; 
	int age; 
	public Person() {
		// TODO Auto-generated constructor stub
	}
	public Person(String name, int age) {
		this.name = name;
		this.age = age;
	}
	public void printRecord( ) {
		System.out.printf("Name : %s\nAge : %d\n",name,age); 
	}
	
}
class Employee extends Person{
	int empid; 
	double salary; 
	public Employee() {
		// TODO Auto-generated constructor stub
	}
	public Employee(String name, int age, int empid, double salary) {
		super(name,age); 
		this.empid = empid;
		this.salary = salary;
	}
	public void displayRecord( ) {
		super.printRecord();
		System.out.printf("Empid : %d\nsalary : %.2f\n",empid,salary);
	}
	
}
public class Program {

	public static void main(String[] args) {
		Person p = new Person("Nilesh", 31); 
		Employee emp = (Employee) p; // downcasting fails 
		//java.lang.ClassCastException:
	}
	public static void main5(String[] args) {
		Person p = new Employee("Nilesh", 31, 1, 1000.00); // upcasting 
		//System.out.println("Name : "+p.name);
		//System.out.println("Age : "+p.age);
		//System.out.println("Empid : "+p.empid);
		//System.out.println("Salary : "+p.salary);
		Employee emp = (Employee) p;// downcasting  
		System.out.println("Name : "+emp.name);
		System.out.println("Age : "+emp.age);
		System.out.println("Empid : "+emp.empid);
		System.out.println("Salary : "+emp.salary);
	}
	public static void main4(String[] args) {
		Employee emp = new Employee("Nilesh", 31, 1, 1000.00);
		Person p = emp; // upcasting 
		//System.out.println("Name : "+p.name);
		//System.out.println("Age : "+p.age);
		emp = (Employee) p; // downcasting  
		System.out.println("Name : "+emp.name);
		System.out.println("Age : "+emp.age);
		System.out.println("Empid : "+emp.empid);
		System.out.println("Salary : "+emp.salary);
	}
	public static void main3(String[] args) {
		Employee emp = new Employee("Nilesh", 31, 1, 1000.00);
//		System.out.println("Name : "+emp.name);
//		System.out.println("Age : "+emp.age);
//		System.out.println("Empid : "+emp.empid);
//		System.out.println("Salary : "+emp.salary);
		//Person p = (Person)emp ;//upcasting
		Person p = emp ;//upcasting
		System.out.println("Name : "+p.name);
		System.out.println("Age : "+p.age);
		//System.out.println("Empid : "+p.empid);
		//System.out.println("Salary : "+p.salary);
	}
	public static void main2(String[] args) {
		Employee emp = new Employee("Nilesh", 31, 1, 1000.00); 
		System.out.println("Name : "+emp.name);
		System.out.println("Age : "+emp.age);
		System.out.println("Empid : "+emp.empid);
		System.out.println("Salary : "+emp.salary);
	}
	public static void main1(String[] args) {
		Person p = new Person("Nilesh", 31); 
		System.out.println("Name : "+p.name);
		System.out.println("Age : "+p.age);

	}

}

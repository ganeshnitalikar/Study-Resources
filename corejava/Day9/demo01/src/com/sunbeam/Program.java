package com.sunbeam;

import java.util.Arrays;
import java.util.Comparator;

class Person{
	private String name; 
	public Person() {
		// TODO Auto-generated constructor stub
	}
	public Person(String name) {
		this.name = name;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	@Override
	public String toString() {
		return String.format("%-20s", name); 
	}
	
	
}
class Student extends Person{
	private int roll; 
	public Student() {
		// TODO Auto-generated constructor stub
	}
	public Student(String name , int roll) {
		super(name);
		this.roll = roll;
	}
	
	public int getRoll() {
		return roll;
	}
	public void setRoll(int roll) {
		this.roll = roll;
	}
	@Override
	public String toString() {
		return String.format("%-20s%-10d",super.toString(),roll); 
	}
	
	
}
class SortByName implements Comparator<Person>{

	@Override
	public int compare(Person x, Person y) {
		return x.getName().compareTo(y.getName()); 
	}
	
}
class SortById implements Comparator<Person>{

	@Override
	public int compare(Person obj1, Person obj2) {
		if(obj1 instanceof Employee && obj2 instanceof Employee) {
			Employee emp1 = (Employee) obj1;
			Employee emp2 = (Employee) obj2;
			return emp1.getEmpid() - emp2.getEmpid(); 
		}
		else if(obj1 instanceof Student && obj2 instanceof Student) {
			Student s1 = (Student) obj1;
			Student s2 = (Student) obj2;
			return s1.getRoll() - s2.getRoll(); 
		}
		else if(obj1 instanceof Employee && obj2 instanceof Student) {
			Employee emp1 = (Employee) obj1;
			Student s1 = (Student) obj2;
			return emp1.getEmpid() - s1.getRoll(); 
		}
		else {
			Student s1 = (Student) obj1;
			Employee emp2 = (Employee) obj2;
			return s1.getRoll() - emp2.getEmpid(); 
		}
	}
	
}
class Employee extends Person{
	private int empid; 
	public Employee() {
		// TODO Auto-generated constructor stub
	}
	public Employee(String name , int empid) {
		super(name);
		this.empid = empid;
	}
	public int getEmpid() {
		return empid;
	}
	public void setEmpid(int empid) {
		this.empid = empid;
	}
	@Override
	public String toString() {
		return String.format("%-20s%-10d",super.toString(),empid); 
	}
	
	
}
public class Program {
	public static Person[] getInstance( ) {
		Person[] arr = new Person[4]; 
		arr[0] = new Employee("Rohan", 3); 
		arr[1] = new Student("Amit", 1); 
		arr[2] = new Employee("Nilesh", 2); 
		arr[3] = new Student("Aditya", 4); 
		return arr; 
 	}
	public static void print(Person[] arr) {
		for(Person p : arr) {
			System.out.println(p.toString());
		}
	}
	public static void main(String[] args) {
		Person[] arr = Program.getInstance(); 
		//Arrays.sort(arr, new SortByName());
		Arrays.sort(arr, new SortById());
		Program.print(arr);
	}

}

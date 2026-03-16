package com.domain;


public class Employee implements Comparable<Employee>{
	private String name; 
	private int empid; 
	private double salary; 
	public Employee() {
		// TODO Auto-generated constructor stub
	}
	public Employee(String name, int empid, double salary) {
		this.name = name;
		this.empid = empid;
		this.salary = salary;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public int getEmpid() {
		return empid;
	}
	public void setEmpid(int empid) {
		this.empid = empid;
	}
	public double getSalary() {
		return salary;
	}
	public void setSalary(double salary) {
		this.salary = salary;
	}
	@Override
	public boolean equals(Object obj) {
		if(obj == null)
			return false; 
		if(this == obj)
			return true; 
		if(!(obj instanceof Employee))
			return false; 
		Employee other = (Employee) obj;
		if(this.empid == other.empid)
			return true; 
		return false; 
	}
	@Override
	public String toString() {
		return String.format("%-20s%-15d%-10.2f",name,empid,salary); 
	}
	@Override
	public int compareTo(Employee o) {
		int diff = this.empid - o.empid; 
		return diff; 
	}
	
	
}
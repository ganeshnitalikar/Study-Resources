package com.sunbeam;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

class Employee{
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
	
	
}
public class Program {
	private static Scanner sc = new Scanner(System.in); 
	private static List<Employee> empList = new ArrayList<>(); 
	
	public static Employee[] getInstances( ) {
		Employee[] arr = new Employee[4]; 
		arr[0] = new Employee("Rohan", 3, 3000.00);
		arr[1] = new Employee("Aditya", 2, 5000.00);
		arr[2] = new Employee("Nilesh", 4, 1000.00);
		arr[3] = new Employee("Sagar", 1, 2000.00);
		return arr; 
	}
	public static void addEmployees(Employee[] arr) {
		for(Employee emp : arr ) {
			empList.add(emp); 
		}
	}
	public static void acceptRecord(int[] empid) {
		System.out.print("Enter the empid : ");
		empid[0] = sc.nextInt(); 
	}
	public static Employee findEmployee(int empid) {
		Employee key = new Employee(); 
		key.setEmpid(empid);
		int idx = empList.indexOf(key); 
		if(idx!=-1) {
			return empList.get(idx); 
		}
		return null; 
	}
	public static void printRecord(Employee e) {
		if(e!=null) {
			System.out.println(e.toString());
		}
		else 
			System.out.println("Employee not found");
	}
	public static boolean removeEmployee(int empid) {
		Employee key = new Employee(); 
		key.setEmpid(empid);
		if(empList.contains(key)) {
			empList.remove(key); 
			return true; 
		}
		return false; 
	}
	public static void updateEmployee(int empid) {
		Employee key = new Employee(); 
		key.setEmpid(empid);
		int index = empList.indexOf(key); 
		if(index!=-1) {
			Employee emp = empList.get(index); 
			System.out.println(emp.toString());
			System.out.println("Which part do you want to update??");
			int choice = sc.nextInt(); 
			sc.nextLine(); 
			switch (choice) {
			case 1:
				System.out.println("Enter the updatedName : ");
				String updatedName = sc.next(); 
				emp.setName(updatedName);
				System.out.println("Name updated Successfully!!");
				break;
			case 2: 
				System.out.println("Enter the updatedId : ");
				int updatedId = sc.nextInt(); 
				emp.setEmpid(updatedId);
				System.out.println("Id updated Successfully!!");
				break; 
			case 3: 
				System.out.println("Enter the updated Salary : ");
				double updatedSalary = sc.nextDouble(); 
				emp.setSalary(updatedSalary);
				System.out.println("Salary updated Successfully!!");
				break; 
			default:
				System.out.println("Invalid choice");
				break;
			}
		}
		else 
			System.out.println("Employee not found!!");
	}
	public static void printEmployees( ) {
		for(Employee emp : empList) {
			System.out.println(emp.toString());
		}
		System.out.println();
	}
	public static int menuList( ) {
		System.out.println("0.Exit");
		System.out.println("1.Add Employees");
		System.out.println("2.Find Employee");
		System.out.println("3.Remove Employee");
		System.out.println("4.Update Employee");
		System.out.println("5.Print Employee");
		System.out.println("Enter the choice : ");
		return sc.nextInt(); 
	}
	public static void main(String[] args) {
		int choice; 
		int[] empid = new int[1]; 
		while((choice = menuList())!=0) {
			switch (choice) {
			case 1:
				empList.clear(); 
				Employee[] arr = Program.getInstances(); 
				Program.addEmployees(arr);
				break;
			case 2: 
				Program.acceptRecord(empid);
				Employee e = Program.findEmployee(empid[0]); 
				Program.printRecord(e);
				break; 
			case 3: 
				Program.acceptRecord(empid);
				boolean removedStatus = Program.removeEmployee(empid[0]); 
				System.out.println(removedStatus ? "Employee removed " : "Employee not found");
				break; 
			case 4: 
				Program.acceptRecord(empid);
				Program.updateEmployee(empid[0]);
				break; 
			case 5: 
				Program.printEmployees(); 
				break; 
			default:
				System.out.println("Invalid choice");
				break;
			}
		}

	}

}





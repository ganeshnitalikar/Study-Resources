package com.sunbeam;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Scanner;

import com.domain.Employee;
import com.util.SortById;
import com.util.SortByName;
import com.util.SortBySalary;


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
		System.out.println("5.Sort Employee");
		System.out.println("6.Print Employee");
		System.out.println("Enter the choice : ");
		return sc.nextInt(); 
	}
	public static int menuList2( ) {
		System.out.println("0.Exit");
		System.out.println("1.SortById");
		System.out.println("2.SortByName");
		System.out.println("3.SortBySalary");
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
				while((choice = menuList2())!=0) {
					Comparator<Employee> comparator = null; 
					switch (choice) {
					case 1:
						comparator = new SortById(); 
						break;
					case 2: 
						comparator = new SortByName(); 
						break; 
					case 3: 
						comparator = new SortBySalary(); 
						break; 
					default:
						System.out.println("Invalid choice");
						break;
					}
					if(comparator!=null) {
						empList.sort(comparator);
					}
				}
			break; 
			case 6: 
				Program.printEmployees(); 
				break; 
			default:
				System.out.println("Invalid choice");
				break;
			}
		}

	}

}





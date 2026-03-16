package com.sunbeam;

import java.util.Arrays;
import java.util.Comparator;
import java.util.Scanner;

import com.domain.Employee;
import com.util.CompareByEmpid;
import com.util.CompareByName;
import com.util.CompareBySalary;

public class Program {
	public static Employee[] getInstances( ) {
		Employee[] arr = new Employee[4];
		arr[0] = new Employee(3, "Nilesh", 3000.00); 
		arr[1] = new Employee(1, "Amit", 5000.00); 
		arr[2] = new Employee(2, "Aditya", 1000.00); 
		arr[3] = new Employee(4, "Amar", 2000.00); 
		return arr; 
	}
	public static void printEmployee(Employee[] arr) {
		for(Employee e : arr) {
			System.out.println(e.toString());
		}
	}
	public static int menuList( ) {
		Scanner sc = new Scanner(System.in); 
		System.out.println("0.Exit");
		System.out.println("1.CompareById");
		System.out.println("2.CompareByName");
		System.out.println("3.CompareBySalary");
		System.out.println("Enter the choice : ");
		return sc.nextInt(); 
	}
	public static void main(String[] args) {
		int choice; 
		Employee[] arr = Program.getInstances(); 
		while((choice = menuList())!=0) {
			Comparator<Employee> comparator = null; 
			switch (choice) {
			case 1:
				comparator = new CompareByEmpid(); 
				break;
			case 2: 
				comparator = new CompareByName(); 
				break; 
			case 3: 
				comparator = new CompareBySalary(); 
			}
			Arrays.sort(arr, comparator);
			// A null value indicates that 
			//the elements' natural ordering should be used.
			Program.printEmployee(arr);
		}

	}

}






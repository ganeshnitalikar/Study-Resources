package com.sunbeam;
class Employee{
	 private int empid; 
	 private String name;
	 private double salary; 
	 public Employee() {
		// TODO Auto-generated constructor stub
	}
	public Employee(int empid, String name, double salary) {
		this.empid = empid;
		this.name = name;
		this.salary = salary;
	}
	public void display( ) {
		System.out.printf("Empid : %d Name : %s salary : %.2f\n",empid,name,salary);
	}
	 
}
public class Program {
	
	public static Employee[] getInstances( ) {
		Employee[] arr = new Employee[3]; 
		arr[0] = new Employee(3, "Rohan", 3000.00);
		arr[1] = new Employee(1, "Ketan", 4000.00);
		arr[2] = new Employee(2, "Nilesh", 1000.00);
		return arr; 
	}
	public static void printEmployee(Employee[] arr) {
		for(int i = 0 ; i < arr.length ; i++)
			arr[i].display();
	}
	public static void main(String[] args) {
		Employee[] arr = Program.getInstances(); 
		Program.printEmployee(arr);
	}
	public static void main4(String[] args) {
		Employee[] arr = new Employee[] {new Employee() , new Employee(), new Employee()};
		for(int i = 0 ; i < arr.length ; i++)
			arr[i].display();
	}
	public static void main3(String[] args) {
		Employee[] arr = new Employee[3]; 
		arr[0] = new Employee(3, "Rohan", 3000.00);
		arr[1] = new Employee(1, "Ketan", 4000.00);
		arr[2] = new Employee(2, "Nilesh", 1000.00);
		
		for(Employee e : arr)
			e.display();
		
	}
	public static void main2(String[] args) {
		Employee[] arr; // reference 
		arr = new Employee[3]; 
		arr[0].display(); //  java.lang.NullPointerException

	}
	public static void main1(String[] args) {
		Employee[] arr; // reference 
		arr = new Employee[3]; 
		System.out.println(arr[0]);
		System.out.println(arr[1]);
		System.out.println(arr[2]);

	}

}

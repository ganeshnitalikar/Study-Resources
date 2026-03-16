package com.sunbeam;

import java.util.Objects;

public class Program {

	public static void main(String[] args) {
		Employee emp1 = new Employee(1, "Nilesh", 1000.00); 
		Employee emp2 = new Employee(1, "Nilesh", 1000.00);
		
		//System.out.println("res : "+emp1.equals(emp2)); // false ( reference comparison) 
			
		//System.out.println("res : "+emp1.equals(emp2)); // false ( reference comparison)
		
		//System.out.println("res : "+emp1.equals(emp1));
		
		//System.out.println("res : "+emp1.equals(null));
		
		//System.out.println("res : "+emp1.equals("emp2"));
		
		System.out.println("res : "+Objects.equals(emp1, emp2));
	}

}

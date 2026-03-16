package com.sunbeam;

import java.util.Objects;

public class Program {

	public static void main(String[] args) {
		Date dt1 = new Date(1, 1, 2000); 
		Date dt2 = new Date(1, 1, 2000); 
		
		boolean flag = (dt1 == dt2); // comparing the references 
		//System.out.println("res : "+flag);
		
		flag = (dt1.equals(dt2)); 
		//System.out.println("res : "+flag);// if not overrided Object class equals method gets called 
		
		flag = (dt1.equals(dt2));// date class equals method will get called 
		//System.out.println("res : "+flag);
		
		flag = (dt1.equals(null)); // null checking  
		//System.out.println("res : "+flag);
		
		flag = (dt1.equals(dt1));  // same object comparison 
		//System.out.println("res : "+flag);
		
		
		flag = (dt1.equals("1-1-2000")); // ClassCastException -- use instanceof
		//System.out.println("res : "+flag);
	
		flag = Objects.equals(dt1, dt2); 
		System.out.println("res : "+flag);
	}

}

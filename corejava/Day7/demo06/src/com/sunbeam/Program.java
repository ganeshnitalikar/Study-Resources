package com.sunbeam;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

//Generic Programming //generic programming -- Java 5.0 or above
class Box<TYPE> {
	private TYPE obj;

	public TYPE getObj() {
		return obj;
	}

	public void setObj(TYPE obj) {
		this.obj = obj;
	}

}

public class Program {

	public static void main(String[] args) {
		Box<Integer> b1 = new Box<Integer>();
		b1.setObj(new Integer(100));
		Integer r1 = b1.getObj(); // TYPE : Integer
		System.out.println(r1);
		
		Box<Double> b2 = new Box<Double>();
		b2.setObj(new Double(11.33));
		Double r2 = b2.getObj(); // TYPE : Double 
		System.out.println("r2 : "+r2);
		
		Box<Long> b3 = new Box<Long>(); 
		b3.setObj(new Long(11));
		Long r3 = b3.getObj();  // TYPE : Long
		System.out.println("r3 : "  + r3);
		
		Box<String> b4 = new Box<String>(); 
		b4.setObj("123");
		String r4 = b4.getObj(); // TYPE : String  
		System.out.println("r4 : " + r4);
		
		Box b5 = new Box();// raw types 
		//b5.getObj(); // get : Object 
		
		Box<Integer> b6 = new Box<Integer>(); 
		//b6.setObj("123"); //type-checking at compile time ( Type-safe) 
		
		List<Integer> list = new ArrayList<Integer>();
		list.add(10); 
		list.add(20); 
		list.add(30); 
		//list.add("50"); // Type-checking at compile time 
		
		for(Integer ele : list) {
			System.out.println(ele);
		}
	}

}





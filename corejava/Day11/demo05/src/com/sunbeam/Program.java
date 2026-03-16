package com.sunbeam;

import java.util.Comparator;
import java.util.Date;
import java.util.function.BinaryOperator;
import java.util.function.Consumer;
import java.util.function.Supplier;

public class Program {
	
	// lambda expr = short-hand implementation of SAM (functional interface)
	// method ref = short-hand of lambda expr
	public static void main(String[] args) {
		
		//BinaryOperator<Integer> op1 = ( a , b) -> Integer.sum(a, b);
		
		//static method reference // static method of a class --> ClassName.method(arg1, arg2); i.e. static method called on ClassName
		BinaryOperator<Integer> op1 = Integer::sum; //Method reference 
		int a = 10 , b = 20; 
		int res = op1.apply(a, b); 
		//System.out.println("res : "+res);
		
		//non-static method reference // non-static method of a class
		//Comparator<String> cmp = ( x , y) -> x.compareTo(y);
		Comparator<String> cmp = String::compareTo; // method Reference 
		String s1 = "Sunbeam" , s2 = "SunBeam"; 
		//System.out.println("res : "+cmp.compare(s1, s2));
	
		
		//object method reference
		//Consumer<Double> c = d -> System.out.println(d);
		Consumer<Double> c = System.out::println; // method reference  
		double d = 11.3; 
		//c.accept(d);
	
		//constructor reference// param-less constructor is called after creating object of given class.
		//Supplier<Date> dt = ( ) -> new Date();
		
		Supplier<Date> dt = Date::new; 
		System.out.println("dt : "+ dt.get());
	}

}






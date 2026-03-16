package com.sunbeam;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;


class Box<T> {
	private T obj;

	public T getObj() {
		return obj;
	}

	public void setObj(T obj) {
		this.obj = obj;
	}

}
public class Program {

	public static void main1(String[] args) {
		Box<?>b1; //? wild-card (Unbounded generic type references)
		b1 = new Box<Integer>(); // OK
		//b1 = new Box<Double>(); // OK
		//b1 = new Box<String>(); // OK
		//b1 = new Box<Number>(); // OK
		//b1 = new Box<Object>(); // OK
		b1.getObj(); // get : Object 
	}
	public static void main2(String[] args) {
		//any type is okay that is Number or inherited from Number
		Box<? extends Number> b1; //(upper-bounded generic type references)
		b1 = new Box<Integer>(); // OK 
		//b1 = new Box<Double>(); // OK 
		//b1 = new Box<Long>(); // OK 
		//b1 = new Box<String>(); //  String is not sub-class of Number 
		//b1 = new Box<Object>(); // Object is a super-class of Number 
		//b1 = new Box<Boolean>(); // Boolean is not a sub-class of Number 
		  b1.getObj(); // get : Number  
	}
	public static void main3(String[] args) {
		//lower-bounded generic type references 
		//any type is okay that is Number or its super-class) 
		Box<? super Number> b1; 
		//b1 = new Box<Integer>(); // NOT OK ( Integer is a sub-class) 
		//b1 = new Box<String>(); // NOT OK 
		//b1 = new Box<Number>(); // OK
		//b1 = new Box<Object>(); // OK 
		//b1.getObj(); // get : Object 
	}
	public static void printAnyBox(Box<?> b1) {
		//Object obj = b1.getObj(); 
		System.out.println("printBox() -- In Box -- " + b1.getObj());
	}
	public static void printNumberBox(Box<? extends Number> b1) {
		Number obj = b1.getObj();  
		System.out.println("printBox() -- In Box -- " + obj);
	}
	public static void printSuperNumberBox(Box<? super Number> b1) {
		Object obj = b1.getObj();   
		System.out.println("printBox() -- In Box -- " + obj);
	}
	public static void main(String[] args) {
		//create 4 boxes --- String , Integer , Number(double) , Object
		Box<Integer> b1 = new Box<Integer>(); 
		b1.setObj(new Integer(11));
		
		Box<String> b2 = new Box<String>(); 
		b2.setObj("123");
		
		Box<Number> b3 = new Box<Number>(); 
		b3.setObj(new Long(11));
		
		Box<Object> b4 = new Box<Object>(); 
		b4.setObj(new Object());
		
		//printAnyBox(b1);
		//printAnyBox(b2);
		//printAnyBox(b3);
		//printAnyBox(b4);
		
		//printNumberBox(b1);
		//printNumberBox(b2); // String is not a Number 
		//printNumberBox(b3);
		//printNumberBox(b4); // Object is not a Number
			
		//printSuperNumberBox(b1); // Integer is not a super-class of Number 
		//printSuperNumberBox(b2); // String is not a super-class of Number
		printSuperNumberBox(b3); // OK
		printSuperNumberBox(b4); // OK 
	}

}





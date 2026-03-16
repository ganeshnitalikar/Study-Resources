package com.sunbeam;

import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Scanner;

public class Program {

	public static void main(String[] args) throws Throwable {
		Scanner sc = new Scanner(System.in); 
		System.out.print("Enter the className : ");
		String className = sc.next(); 
		Class<?> c = Class.forName(className); 
		
		System.out.println("Name : " +c.getName());
		System.out.println("Parent : "+c.getSuperclass());
		
		Method[] method = c.getDeclaredMethods(); 
		
		for(Method m : method) {
			System.out.println("Methods : "+m.toString());
		}
		
		Field[] fields = c.getDeclaredFields(); 
		for(Field f : fields) {
			System.out.println("Fields : "+f.toString());
		}
		Constructor<?>[] ctors = c.getDeclaredConstructors(); 
		for (Constructor<?> ctor : ctors) {
			System.out.println(ctor.toString());
		}
		
		Class<?>[] intfs = c.getInterfaces(); 
		for (Class<?> intf : intfs) {
			System.out.println("Interfaces : "+ intf.getName());
		}
	}

}






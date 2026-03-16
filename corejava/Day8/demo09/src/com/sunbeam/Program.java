package com.sunbeam;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedList;

public class Program {

	public static void main(String[] args) {
		//Collection<String> c = new ArrayList<String>( );
		Collection<String> c = new LinkedList<>(); 
		c.add("India");
		c.add("USA");
		c.add("France");
		c.add("Germany");
		c.add("England");
		c.add(null); 
		c.add("Iran");
		c.add("India");
		
		System.out.println("size : "+c.size());
		
		System.out.println("toString() : "+c.toString());
		System.out.print("Strings : ");
		for(String str : c) {
			System.out.print(str + " ");
		}
		c.remove("USA");
		System.out.println();
		System.out.println("toString() : "+c.toString());
		System.out.println();
		
		System.out.print("FWD traversing : ");
		Iterator<String> itr = c.iterator(); 
		while(itr.hasNext()) {
			String ele = itr.next(); 
			System.out.print(ele + " ");
		}
	}

}





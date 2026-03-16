package com.sunbeam;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class Program {

	public static void main(String[] args) {
		List<String> list = new ArrayList<>();
		list.add("India");
		list.add("USA");
		list.add("France");
		list.add("Germany");
		list.add("England");
		list.add("Iran");
		list.add("India");
		
		System.out.println("toString: " + list.toString());
		
		System.out.println("size : "+list.size()); //7 
		
		//get() , set() , add() , remove() 
		
		// add() -- at index
		
		list.add(3, "Italy");
		System.out.println("toString : "+list.toString()); 
		
		int index = 5; 
		String e5 = list.get(index); 
		System.out.println("ele : "+e5);
		
		e5 = e5.toUpperCase(); 
		list.set(index, e5); 
		System.out.println("toString : "+list.toString());
		
		list.remove(index); 
		System.out.println("toString : "+list.toString());
		
		String find = "USA"; 
		boolean found = list.contains(find); 
		if(found)
			System.out.println(find + " found ");
		else 
			System.out.println("Not found");
		
		//indexOf() , lastIndexOf() ---(find the element and access it )
		int idx = list.indexOf(find); 
		if(idx!=-1) {
			System.out.println(find + " found at index " + idx);
		}
		else 
			System.out.println("Not found");
		
		idx = list.lastIndexOf(find); 
		if(idx!=-1) {
			System.out.println(find + " found at index " + idx);
		}
		else 
			System.out.println("Not found");
		
		System.out.print("FWD : ");
		Iterator<String> trav = list.iterator(); 
		while(trav.hasNext()) {
			String ele = trav.next(); 
			System.out.print(ele + " ");
		}
	}
	

}






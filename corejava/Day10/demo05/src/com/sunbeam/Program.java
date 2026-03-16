package com.sunbeam;

import java.util.Collections;
import java.util.Iterator;
import java.util.TreeSet;

public class Program {

	public static void main(String[] args) {
		TreeSet<String> set = new TreeSet<>(); 
		Collections.addAll(set, "A","B","C","D","E","F","G","H"); 
		
		System.out.println("set : "+set.toString());
		
		//System.out.println("First : "+set.first());
		
		//System.out.println("First : "+set.last());
		
		//System.out.println("headSet : "+set.headSet("E"));//[A, B, C, D]
		
		//System.out.println("headSet : "+set.tailSet("E") );//[E, F, G, H]
		  
		//System.out.println("SubSet : "+set.subSet("A", "D"));//[A, B, C]
	
		//System.out.println("higher : "+set.higher("D"));// E
		
		//System.out.println("lower : "+set.lower("D"));// C
		
		System.out.print("Desc Iterator : ");
		Iterator<String> itr = set.descendingIterator(); 
		while(itr.hasNext()) {
			String ele = itr.next(); 
			System.out.print(ele + " ");
		}
	}
	

}

package com.sunbeam;

import java.util.Comparator;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.TreeSet;

public class Program {
	
	 //If this set already contains the element, 
	 //the call leaves the set unchanged and returns false
	
	public static void main1(String[] args) {
		//Set<String> set = new HashSet<>();
		//Set<String> set = new LinkedHashSet<>();
		Set<String> set = new TreeSet<>(); 
		set.add("India"); // return true 
		set.add("USA"); // return true 
		set.add("India");//return false "already exists" 
		set.add("Germany"); // return true 
		set.add("Japan"); //return true 
		set.add("USA"); // return false "already exists" 
		set.add("France");//return true  
		set.add("Germany");// return false "already exists"
		
		System.out.println("size : "+set.size());
		
		for(String s : set) {
			System.out.println(s);
		}

	}
	public static void main(String[] args) {
		class StringDescComparator implements Comparator<String>{

			@Override
			public int compare(String x, String y) {
				return y.compareTo(x); 
			}
			
		}
		Set<String> set = new TreeSet<>(new StringDescComparator()); 
		set.add("India"); // return true 
		set.add("USA"); // return true 
		set.add("India");//return false "already exists" 
		set.add("Germany"); // return true 
		set.add("Japan"); //return true 
		set.add("USA"); // return false "already exists" 
		set.add("France");//return true  
		set.add("Germany");// return false "already exists"
		
		for(String s : set) {
			System.out.println(s);
		}
	}

}

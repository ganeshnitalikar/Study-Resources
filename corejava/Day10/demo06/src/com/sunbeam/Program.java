package com.sunbeam;

import java.util.HashSet;
import java.util.Set;

public class Program {

	public static void main(String[] args) {
		//Box b1  = new Box(1, 2, 3);
		//Box b2 =  new Box(1,2,4);
		
		//System.out.println(b1.hashCode());
		//System.out.println(b2.hashCode());
		
		Set<Box> set = new HashSet<>(); 
		set.add(new Box(1, 1, 1)); 
		set.add(new Box(1, 1, 1)); 
		set.add(new Box(1, 1, 1)); 
		set.add(new Box(1, 1, 1)); 
		System.out.println("size "+ set.size());
	}

}

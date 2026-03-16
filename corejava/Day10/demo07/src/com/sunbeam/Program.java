package com.sunbeam;

import java.util.Collection;
import java.util.HashMap;
import java.util.Hashtable;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Scanner;
import java.util.Set;
import java.util.TreeMap;

public class Program {

	public static void main(String[] args) {
		//Map<Integer,String> map = new HashMap<>();
		//Map<Integer,String> map = new LinkedHashMap<>();
		//Map<Integer,String> map = new TreeMap<>();
		Map<Integer,String> map = new Hashtable<>(); 
		map.put(415110, "Karad - Satara"); // returns -- null
		map.put(411052, "Hinjawadi - Pune"); // returns -- null
		map.put(411046, "Katraj - Pune"); // returns -- null
		map.put(400027, "Byculla - Mumbai"); // returns -- null
		map.put(411002, "Bajirao Rd - Pune"); // returns -- null
		map.put(411037, "Marketyard - Pune"); // returns -- null
		map.put(411007, "Aundh - Pune"); // returns -- null
		map.put(411052, "HINJEWADI - Pune"); // when key is duplicate, value is overwritten
		
		System.out.println("size : "+map.size());
		
		//Scanner sc = new Scanner(System.in); 
		//System.out.print("Enter the pin :");
		//int pin = sc.nextInt(); 
		//String area = map.get(pin);
		//String area = map.getOrDefault(pin, "Pin not avail"); 
		//System.out.println("Area : "+area);
		
		//Set<Integer> keys = map.keySet(); 
		/*
		for(Integer key : keys) {
			System.out.println(key);
		}*/ 
		Collection<String> vals = map.values(); 
		/*
		for(String val : vals) {
			System.out.println(val);
		}*/ 
		Set<Entry<Integer, String>> entSet = map.entrySet(); 
		for (Entry<Integer, String> en : entSet) {
			Integer keys = en.getKey(); 
			String values = en.getValue(); 
			System.out.println(keys  + " " + values);
		}
	}

}





package com.sunbeam;

import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Set;

public class Program {
	public static void getKeys(Map<Integer, String> map) {
		Set<Integer> keys = map.keySet(); 
		for(Integer key : keys) {
			System.out.println(key);
		}
	}
	public static void getValues(Map<Integer, String> map) {
		Collection<String> vals = map.values(); 
		for(String val : vals) {
			System.out.println(val);
		}
	}
	public static void getKeyValuePair(Map<Integer, String> map) {
		Set<Entry<Integer, String>> entSet = map.entrySet(); 
		for (Entry<Integer, String> en : entSet) {
			Integer keys = en.getKey(); 
			String values = en.getValue(); 
			System.out.println(keys + " " + values);
		}
	}
	public static void getValueByKey(Map<Integer, String> map) {
		Set<Integer> keys = map.keySet(); 
		for(Integer key : keys) {
			String val = map.get(key); 
			System.out.println(val);
		}
	}
	public static void removeEntry(Map<Integer, String> map) {
		Integer key = new Integer(700); 
		if(map.containsKey(key)) {
			String val = map.remove(key); 
			System.out.println(val + " is removed ");
		}
	}
	public static void main(String[] args) {
		Map<Integer,String> map = new HashMap<>(); 
		map.put(103, "DAC");
		map.put(300, "DMC"); 
		map.put(567, "KDAC"); 
		map.put(600, "DITISS"); 
		map.put(455, "DBDA"); 
		map.put(700, "DAC"); 
		//Program.getKeys(map);
		//Program.getValues(map);
		//Program.getKeyValuePair(map);
		  Program.removeEntry(map);
	}

}

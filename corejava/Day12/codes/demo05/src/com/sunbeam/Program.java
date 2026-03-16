package com.sunbeam;

import java.nio.charset.Charset;
import java.util.SortedMap;

public class Program {

	public static void main(String[] args) {
		SortedMap<String, Charset> map = Charset.availableCharsets(); 
		//System.out.println("size  : "+ map.size());
		map.forEach((K,V) -> System.out.println(K + "--" + V));
	}

}

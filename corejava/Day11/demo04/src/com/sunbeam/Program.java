package com.sunbeam;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.IntSummaryStatistics;
import java.util.List;
import java.util.TreeSet;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
import java.util.stream.Stream;

public class Program {

	public static void main1(String[] args) {
		Integer[] arr = {11, 22, 33, 44 , 55}; 
		// Array -- Stream 
		Stream<Integer> strm = Arrays.stream(arr); 
		
		strm
		.forEach(e -> System.out.println(e));
	}
	public static void main2(String[] args) {
		List<String> list = new ArrayList<>(); 
		list.add("A sequence of elements supporting sequential and parallel aggregate operations.");
		list.add("In addition to Stream, which is a stream of object references, there are primitive specializations for IntStream.");
		list.add("To perform a computation, stream operations are composed into a stream pipeline.");	
		
		Stream<String> strm = list.stream(); 
		
		strm
		.forEach(e -> System.out.println(e));
	}
	public static void main3(String[] args) {
		TreeSet<Integer> set = new TreeSet<>();
		Collections.addAll(set,1,2,3,4,5,6,7,8,9,10); 
		
		Stream<Integer> strm = set.stream(); 
		
		//Integer res = strm.reduce(0, (a,b) -> a + b);
		
		Integer res = strm.reduce(0, (a,b) -> {
			System.out.println(" a " + a + " b " + b);
			return a + b; 
		});
		System.out.println("res : "+res);
	}
	public static void main4(String[] args) {
		Stream<Integer> strm = Stream.iterate(1, i -> i + 1).limit(10); 
		int n = 5; 
		strm
		.map( i -> i * n )
		.forEach(e -> System.out.println(e));
	}
	public static void main5(String[] args) {
		Stream<Integer> strm = Stream.of(1,2,3,4,5,6,7,8,9,10); 
	
		
		List<Integer> list = strm
		.collect(Collectors.toList());
		
		System.out.println(list);
	}
	public static void main(String[] args) {
		IntStream strm = IntStream.of(1,2,3,4,5,6,7,8,9,10); 
	
		int res = strm.reduce(0, (a,b) -> a + b); 
		//System.out.println("res : "+res);
		
		IntStream strm1 = IntStream.of(1,2,3,4,5,6,7,8,9,10); 
		IntSummaryStatistics sumStats = strm1.summaryStatistics();   
		System.out.println(sumStats);
	}

}







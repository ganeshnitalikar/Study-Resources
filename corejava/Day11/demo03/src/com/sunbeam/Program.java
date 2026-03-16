package com.sunbeam;

import java.util.stream.Stream;

public class Program {

	public static void main1(String[] args) {
		String[] names = {"Smita", "Rahul", "Rachana", "Amit", "Shraddha", "Nilesh", "Rohan", "Pradnya", "Rohan", "Pooja", "Lalita"};
		
		Stream<String> strm = Stream.of(names); 
		//Create Stream and display all names
		strm
		.forEach(e -> System.out.println(e));
	}
	public static void main2(String[] args) {
		//Get all names ending with "a"
		String[] names = {"Smita", "Rahul", "Rachana", "Amit", "Shraddha", "Nilesh", "Rohan", "Pradnya", "Rohan", "Pooja", "Lalita"};
		
		Stream<String> strm = Stream.of(names); 
		strm
		.filter(word -> word.endsWith("a"))
		.forEach(e -> System.out.println(e));	
	}
	public static void main3(String[] args) {
		String[] names = {"Smita", "Rahul", "Rachana", "Amit", "Shraddha", "Nilesh", "Rohan", "Pradnya", "Rohan", "Pooja", "Lalita"};
		//Convert all names into upper case
		Stream<String> strm = Stream.of(names);
		
		strm
		.map(word -> word.toUpperCase())
		.forEach(e -> System.out.println(e));
	}
	public static void main4(String[] args) {
		String[] names = {"Smita", "Rahul", "Rachana", "Amit", "Shraddha", "Nilesh", "Rohan", "Pradnya", "Rohan", "Pooja", "Lalita"};
		//sorted()
		Stream<String> strm = Stream.of(names);
		
		strm
		.sorted()
		.forEach(e -> System.out.println(e));
	}
	public static void main5(String[] args) {
		String[] names = {"Smita", "Rahul", "Rachana", "Amit", "Shraddha", "Nilesh", "Rohan", "Pradnya", "Rohan", "Pooja", "Lalita"};
		
		Stream<String> strm = Stream.of(names);
		
		strm
		.sorted((x,y) ->  y.compareTo(x))
		.forEach(e -> System.out.println(e));
	}
	public static void main6(String[] args) {
		//leave first 2 names and print next 4 names
		String[] names = {"Smita", "Rahul", "Rachana", "Amit", "Shraddha", "Nilesh", "Rohan", "Pradnya", "Rohan", "Pooja", "Lalita"};
		//Convert all names into upper case
		Stream<String> strm = Stream.of(names);
		
		strm
		.skip(2)
		.limit(4)
		.forEach(e -> System.out.println(e));
	}
	public static void main7(String[] args) {
		// remove duplicate names
		String[] names = {"Smita", "Rahul", "Rachana", "Smita", "Rahul", "Nilesh", "Rohan", "Pradnya", "Rohan", "Pooja", "Lalita"};
		
		Stream<String> strm = Stream.of(names);
		
		strm
		.distinct()
		.forEach(e -> System.out.println(e));
	}
	public static void main(String[] args) {
		String[] names = {"Smita", "Rahul", "Rachana", "Amit", "Shraddha", "Nilesh", "Rohan", "Pradnya", "Rohan", "Pooja", "Lalita"};
		
		Stream<String> strm = Stream.of(names);
		
		long cnt = strm
		.count(); 
		System.out.println(cnt);
		
	
	}

}

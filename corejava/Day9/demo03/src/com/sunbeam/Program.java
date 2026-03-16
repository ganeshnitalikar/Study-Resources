package com.sunbeam;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.ListIterator;

public class Program {
	public static void main(String[] args) {
		List<Book> list = new ArrayList<>();
		Collections.addAll(list, 
			new Book(4, "The Alchemist", "Novel", 493.23),
		    new Book(1, "The Archer", "Novel", 723.53),
		    new Book(5, "The Fountainhead", "Novel", 652.73),
		    new Book(2, "Atlas Shrugged", "Novel", 872.94),
		    new Book(6, "Harry Potter", "Novel", 423.68),
		    new Book(3, "Lord of Rings", "Novel", 621.53)	
		); 
		
		for(Book b : list) {
			System.out.println(b.toString());
		}
		System.out.println();
		//random access -- get()
		int index = 3; 
		Book bk = list.get(index); 
		System.out.println(bk.toString());
		
		System.out.println("FWD traversing : ");
		//Bidirectional - Traversing 
		ListIterator<Book> itr = list.listIterator(); 
		while(itr.hasNext()) {
			Book ele = itr.next(); 
			System.out.println(ele.toString());
		}
		System.out.println("REV traversing : ");
		itr = list.listIterator(list.size()); 
		
		while(itr.hasPrevious()) {
			Book ele = itr.previous(); 
			System.out.println(ele.toString());
		}
		
		// searching -- find given element -- indexOf(), lastIndexOf(), contains(), 
		//remove(obj)
		//	to function these methods correctly, the element class (like Book) 
		//must have overridden equals() method
		//	and equals() should compare on desired fields (like id).
		System.out.println();
		int id = 5; 
		Book key = new Book(); 
		key.setId(id);
		
		int idx = list.indexOf(key); 
		if(idx!=-1) {
			 Book b = list.get(idx); 
			 System.out.println( b + " is a found at location " + idx);
		}
		else 
			System.out.println("Book not found");
		
		System.out.println();
		
		Collections.sort(list);
		
		System.out.println("ID: ");
		for(Book b : list) {
			System.out.println(b.toString());
		}
		
		System.out.println();
		
		class BookNameComparator implements Comparator<Book>{

			@Override
			public int compare(Book x, Book y) {
				return x.getName().compareTo(y.getName()); 
			}
		}
		Collections.sort(list, new BookNameComparator());
		System.out.println("Name : ");
		for(Book b : list) {
			System.out.println(b.toString());
		}
		System.out.println();
		
		class BookPriceComparator implements Comparator<Book>{

			@Override
			public int compare(Book x, Book y) {
				int diff = Double.compare(x.getPrice(),y.getPrice()); 
				return diff; 
			}
		}
		System.out.println("Price : ");
		list.sort(new BookPriceComparator());
		for(Book b : list) {
			System.out.println(b.toString());
		}
		System.out.println("Max Price : ");
		Book maxPrice = Collections.max(list , new BookPriceComparator()); 
		System.out.println(maxPrice);
	}
}





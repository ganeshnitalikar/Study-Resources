package com.sunbeam;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

public class Program {

	public static void main1(String[] args) {
		List<Integer> list = new ArrayList<>(); //Fail - Fast iterators 
		Collections.addAll(list, 10,20,30,40,50); 
		
		Iterator<Integer> itr = list.iterator(); 
		while(itr.hasNext()) {
			Integer ele = itr.next(); 
			System.out.println(ele);
			if(ele == 30)
				list.add(3, 33);
		}

	}

	public static void main(String[] args) {
		List<Integer> list = new CopyOnWriteArrayList<>(); // Fail - Safe iterators
		Collections.addAll(list, 10, 20, 30, 40, 50);
		Iterator<Integer> itr = list.iterator();
		while (itr.hasNext()) {
			Integer ele = itr.next();
			System.out.println(ele);
			if (ele == 30)
				list.add(3, 33);
		}
		System.out.println("Updated List : ");
		itr = list.iterator();
		while (itr.hasNext()) {
			Integer ele = itr.next();
			System.out.println(ele);
		}

	}

}







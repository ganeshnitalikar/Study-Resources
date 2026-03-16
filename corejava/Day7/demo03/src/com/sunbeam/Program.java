package com.sunbeam;

public class Program {

	public static void main(String[] args) {
		try {
			Time t1 = new Time();
			t1.setHrs(111);
			t1.setMins(1);
			t1.setSecs(1);
			System.out.println("Time : "+t1.toString());
		} catch (InvalidTimeException e) {
			System.out.println("InvalidField : "+e.getInvalidField());
			System.out.println("InvalidField : "+e.getInvalidValue());
			System.out.println("Message : "+e.getMessage());
		}
	}

}

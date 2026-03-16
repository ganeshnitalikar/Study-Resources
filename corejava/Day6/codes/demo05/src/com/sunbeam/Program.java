package com.sunbeam;

public class Program {

	public static void main1(String[] args) {
	// String class in Java -- represents immutable "sequence of characters"
	// length() returns number of chars
	// charAt() returns char at given index -- 0 to length()-1
	// "str" reference is created on "stack"
	// "Sunbeam" string literal/constant is created on String pool (in heap)
	//"Sunbeam" string literal/constant is created on String pool (in heap)
		String str = "Sunbeam"; 
		System.out.println("Length : "+str.length());
		
		for(int i = 0 ; i < str.length() ; i++) {
			char ch = str.charAt(i);
			System.out.print(ch);
		}
		

	}
	public static void main2(String[] args) {
		// new String objects are created on heap 
		String str = new String("Sunbeam"); // heap section
		System.out.println("Length : "+str.length());
		
		for(int i = 0 ; i < str.length() ; i++) {
			char ch = str.charAt(i);
			System.out.print(ch);
		}
	}
	public static void main3(String[] args) {
		String str = "Sunbeam Infotech"; 
		char ch = 'e'; 
		int idx = str.indexOf(ch); 
		System.out.println(" char " + ch + " is at index " + idx); // 4
		
		ch = 't'; 
		idx = str.indexOf(ch); 
		System.out.println(" char " + ch + " is at index " + idx); //12 
		
		ch = 'e'; 
		idx = str.lastIndexOf(ch); 
		System.out.println(" char " + ch + " is at index " + idx); //13 
		
		ch = 'x'; 
		idx = str.indexOf(ch); 
		System.out.println(" char " + ch + " is at index " + idx); //-1 
	}
	public static void main4(String[] args) {
		//toUpperCase(), toLowerCase() // strings are immutable.
		// operations performed on string will create a new object with modified contents.
		String str = "Sunbeam"; 
		String s1 = str.toUpperCase(); 
		System.out.println(s1);
		
		String s2 = str.toLowerCase(); 
		System.out.println(s2);
	}
	public static void main5(String[] args) {
		//concat -- concatenation of strings -- non-static method 
		String s1 = "Sunbeam" , s2 = "Infotech";
		String str = s1.concat(s2); 
		System.out.println(str);
	}
	public static void main6(String[] args) {
		// substring()
		String str = "Sunbeam Infotech"; 
		String s1 = str.substring(7); 
		System.out.println(s1);
		String s2 = str.substring(8, 12); 
		System.out.println(s2);//Inf 
	}
	public static void main7(String[] args) {
		String str = "this is just an example"; 
		String[] parts = str.split(" "); 
		for(String part : parts)
			System.out.println(part);
	}
	public static void main8(String[] args) {
		//trim -- removes leading and trailing space 
		String str = "      Sunbeam Infotech      "; 
		System.out.println("length : "+str.length());// 28 
		String s2 = str.trim(); 
		System.out.println("length : "+s2.length());
	}
	public static void main(String[] args) {
		//format 
		int year = 1998; 
		String str = "Sunbeam Karad"; 
		String s1 = String.format("%s was founded in year %d",str,year); 
		System.out.println(s1);
	}

}




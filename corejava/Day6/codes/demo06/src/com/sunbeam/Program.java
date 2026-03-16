package com.sunbeam;

public class Program {

	public static void main1(String[] args) {
		StringBuffer sb1 = new StringBuffer(); 
		sb1.append("Nilesh"); // append(string)  
		sb1.append(40); // append(int) 
		sb1.append('M'); //append(char)
		sb1.append(75.45); //append(float) 
		
		String str = sb1.toString(); 
		
		System.out.println("str : "+str);

	}
	public static void main2(String[] args) {
		// capacity is size of internal char array
	    // length is number of chars stored in that array
		StringBuffer sb1 = new StringBuffer();
		System.out.printf("capacity : %d Length : %d\n",sb1.capacity(),sb1.length()); // 16 0 
		sb1.append("0123456789"); 
		System.out.printf("capacity : %d Length : %d\n",sb1.capacity(),sb1.length()); // 16 10
		sb1.append("ABCDEF"); 
		System.out.printf("capacity : %d Length : %d\n",sb1.capacity(),sb1.length()); // 16 16
		sb1.append("GHIJKL"); 
		System.out.printf("capacity : %d Length : %d\n",sb1.capacity(),sb1.length()); // 34 22
	}
	public static void main3(String[] args) {
		// StringBuffer (since Java 1.0) is thread-safe.
		// Internally uses synchronization objects, which slow down the execution.
		// StringBuilder (since Java 5.0) is not thread-safe.
		//Not using synchronization objects, due to which it is faster than StringBuffer.
		// StringBuilder methods are same as StringBuffer methods.
		StringBuilder sb1 = new StringBuilder("Sunbeam"); 
		sb1.reverse(); 
		System.out.println(sb1);
	}
	public static void main4(String[] args) {
		class Box{
			private int length; 
			private int breadth; 
			private int height; 
			
			public Box() {
				// TODO Auto-generated constructor stub
			}
			public Box(int length, int breadth, int height) {
				this.length = length;
				this.breadth = breadth;
				this.height = height;
			}
			/*
			//creating string with string concatenation is not efficient( space and time)
			@Override
			public String toString() {
				return "Box [length=" + length + ", breadth=" + breadth + ", height=" + height + "]";
			}*/ 
			//more efficient than string concatenation -- String.format() since Java 5.0
			/*
			@Override
			public String toString() {
				return String.format("Length : %d breadth : %d height : %d",length,breadth,height); 
			}*/ 
			// more efficient than string concatenation -- Since Java 1.0
			
			/*
			@Override
			public String toString() {
				StringBuffer sb1 = new StringBuffer(); 
				sb1.append("Length : "); 
				sb1.append(length); 
				sb1.append("Breadth : "); 
				sb1.append(breadth); 
				sb1.append("Height : "); 
				sb1.append(height); 
				
				return sb1.toString(); 
			}*/ 
			
			//more efficient than StringBuffer -- Since Java 5.0 
			@Override
			public String toString() {
				StringBuilder sb1 = new StringBuilder(); 
				String str 
				   = sb1.append("Length : ")
				   .append(length)
				   .append(" Breadth : ")
				   .append(breadth)
				   .append("Height : ")
				   .append(height)
				   .toString(); 
			    return str; 	
				
			}
			
			
		}
		Box b1 = new Box(10, 10, 10); 
		//System.out.println(b1.toString());
		
		
	}
	public static void main(String[] args) {
		String str1 = "Sunbeam"; 
		StringBuffer sb1 = new StringBuffer("Sunbeam"); 
		String str2 = "Sunbeam";
		System.out.println("Res : "+str1.equals(sb1.toString()));
	}

}

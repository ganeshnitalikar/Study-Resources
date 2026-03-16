package com.sunbeam;
class Outer{
	
	static int outerField1 = 10; 
	int field = 20; 
	static int outerField2 = 30;
	
	static class Inner{
		static int InnerField1 = 40; 
		int field = 50; 
		static int InnerField2 = 60;
		
		public void display( ) {
			//System.out.println("OuterField : "+outerField1);
			//System.out.println("OuterField : "+Outer.outerField1);
			//System.out.println("field : "+field);
			
			System.out.println("InnerField : "+InnerField1);
			System.out.println("field : "+field);
			System.out.println("InnerField : "+InnerField2);
		}
	}
}
public class Program {

	public static void main(String[] args) {
		Outer.Inner inObj = new Outer.Inner(); 
		inObj.display();

	}

}

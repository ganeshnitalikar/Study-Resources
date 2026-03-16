package com.sunbeam;
class Outer{
	
	static int outerField1 = 10; 
	int field = 20; 
	static int outerField2 = 30;
	
	class Inner{
		final static int InnerField1 = 40; 
		int field = 50; // OK  
		int InnerField2 = 60;//OK 
		
		public void display( ) {
			//System.out.println("OuterField : "+outerField1);// OK
			//System.out.println("field : "+Outer.this.field);// OK
			//System.out.println("field : "+outerField2);// OK
			
			System.out.println("InnerField1  : "+InnerField1);
			System.out.println("Field  : "+field);
			System.out.println("InnerField2  : "+InnerField2);
		}
	}
}
public class Program {

	public static void main(String[] args) {
		Outer outer = new Outer(); 
		Outer.Inner inObj = outer.new Inner(); 
		inObj.display();

	}

}

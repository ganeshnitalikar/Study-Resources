package com.sunbeam;
class MyClass{
	public MyClass() {
		System.out.println("MyResource allocated ");
	}
	// GC will call finalize method before destroying the object 
	@Override
	protected void finalize() throws Throwable {
		System.out.println("Resource released");
	}
}
public class Program {

	public static void main(String[] args) {
		MyClass obj = new MyClass(); 
		obj = null; // elgible for GC 
		System.gc(); //requests the GC 
		System.out.println("Exit");
	}

}

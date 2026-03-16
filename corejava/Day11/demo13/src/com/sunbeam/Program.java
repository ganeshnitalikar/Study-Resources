package com.sunbeam;

import java.util.ArrayList;
import java.util.List;
@Deprecated
class Test{
	@Deprecated
	public void oldMethod( ) {
		//TODO
	}
	public void newMethod( ) {
		//TODO 
	}
}
public class Program {

	@SuppressWarnings("rawtypes")
	public static void main1(String[] args) {
		@SuppressWarnings("unused")
		String str = "Hello";
		List list = new ArrayList();   

	}
	public static void main(String[] args) {
		Test t1 = new Test(); 
		t1.oldMethod();
		
		t1.newMethod(); 
	}

}

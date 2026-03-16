package com.sunbeam;

import java.io.IOException;

public class Program {

	public static void main(String[] args) throws Throwable {
		System.out.println("START");
		Runtime rt = Runtime.getRuntime(); 
		Process process = rt.exec("Notepad"); 
		int status = process.waitFor(); 
		System.out.println("EXIT status : "+ status);
		System.out.println("END");
	}

}

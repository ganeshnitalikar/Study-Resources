package com.sunbeam;

import java.io.File;
import java.sql.Date;
import java.util.Scanner;

public class Program {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in); 
		System.out.println("Enter the srcPath : ");
		String srcPath = sc.next(); 
		File file = new File(srcPath);
		
		if(!file.exists()) {
			System.out.println("Invalid path");
			System.exit(0);
		}
		if(file.isDirectory()) {
			String[] listing = file.list(); 
			for(String ls : listing) {
				System.out.println(ls.toString());
			}
		}
		else if(file.isFile()) {
			System.out.println("Name : "+file.getName());
			System.out.println("Parent Name : "+file.getParent());
			System.out.println("File Permissions : ");
			if(file.canRead())
				System.out.print("Readable ,");
			if(file.canWrite())
				System.out.print("Writable ,");
			if(file.canExecute())
				System.out.println("Executable");
			long lastModified = file.lastModified(); 
			System.out.println("Last Modified : "+new Date(lastModified));
		}
		else {
			System.out.println("Niether a directory nor a file");
		}

	}

}

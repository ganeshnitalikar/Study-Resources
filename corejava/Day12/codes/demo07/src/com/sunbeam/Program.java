package com.sunbeam;

import java.io.FileReader;

public class Program {

	public static void main(String[] args) {
		int data; 
		try(FileReader rd = new FileReader("File2.txt")){
			while((data = rd.read())!=-1) {
				System.out.print((char)data);
			}
		}//rd.close(); 
		catch (Exception e) {
			e.printStackTrace();
		}

	}

}

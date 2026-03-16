package com.sunbeam;

import java.io.FileReader;
import java.nio.charset.Charset;

public class Program {

	public static void main(String[] args) {
	  Charset charset = Charset.forName("UTF-16LE");
	  int data; 
	  try(FileReader rd = new FileReader("File2.txt", charset)){
		  while((data = rd.read())!=-1) {
			  System.out.print((char)data);
		  }
	  }
	  catch (Exception e) {
		e.printStackTrace();
	}

	}

}

import java.util.ArrayList;
import java.util.List;

public class Program {

	public static void main1(String[] args) {
		//converting primitive to wrapper -> Boxing 
		int a = 10; // primitive 
		Integer b = new Integer(a); // Boxing 
		Integer  c = a; // auto-boxing ( java 5.0) 
		
		//Converting wrapper to primitive -> unboxing 
		int d = b.intValue(); // unboxing 
		int e = b; // auto-unboxing ( java 5.0) 
		
	}
	public static void main2(String[] args) {
		//Boxing and unboxing takes more space and more time 
		Integer x = 10;  // autoboxing 
		Integer y = 20;  // autoboxing 
		Integer z = x + y; 
		/*
		    x is auto-unboxed to 10 
		    y is auto-unboxed to 20 
		    10 + 20 -> 30 
		    30 is auto-boxed to z 
		 
		*/
		System.out.println("z : "+z);
	}
	public static void main3(String[] args) {
		Integer x = 10; 
		int y = 20; 
		List list = new ArrayList();
		list.add(x); // x -> Integer 
		list.add(new Integer(y));// Boxing 
		list.add(y); // auto-boxing
		System.out.println(list);
		
	}
	public static void main(String[] args) {
		System.out.println("Max_value : "+Integer.MAX_VALUE);
		System.out.println("Min_value : "+Integer.MIN_VALUE);
	}
	
}








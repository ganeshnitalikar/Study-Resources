
public class Program {

	public static void main1(String[] args) {
		//use of primitive as Objects
		int a = 10; // primitive 
		Integer b = new Integer(a); 
		
		//type-conversions 
		double d = b.doubleValue(); 
		float f = b.floatValue(); 
		int i = b.intValue(); 
		byte by = b.byteValue(); 
		String str = b.toString(); 
//		System.out.println(d);
//		System.out.println(f);
//		System.out.println(i);
//		System.out.println(by);
//		System.out.println(str);
		
		//Byte byt = new Byte(by); // wrapper -> Byte 
		
	}
	public static void main(String[] args) {
		int a = 10; 
		int b = 20; 
		int maxInt = Integer.max(a, b); 
		System.out.println("max : "+maxInt);
		
		int minInt = Integer.min(a, b); 
		System.out.println("min : "+minInt);
	}

}

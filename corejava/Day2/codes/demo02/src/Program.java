
public class Program {

	public static void main1(String[] args) {
		//Converting primitive to wrapper -> Boxing 
		int a = 10; // primitive 
		Integer b = new Integer(a); // Boxing 
		
		//Converting wrapper to primitive --> Unboxing 
		int c = b.intValue(); // unboxing 
		
	}
}

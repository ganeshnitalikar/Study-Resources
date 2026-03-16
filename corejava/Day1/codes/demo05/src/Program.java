
public class Program {

	public static void main1(String[] args) {
		short s = 10; 
		int i = s; // short --> int ( widening ) 
		System.out.println(s);
		System.out.println(i);

	}
	public static void main(String[] args) {
		int i = 10; 
		short s = (short) i; // int --> short ( narrowing) ( explicit casting compulsory)
		System.out.println(i);
		System.out.println(s);
	}

}

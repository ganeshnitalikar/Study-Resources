
public class Program {
	
	
	//entry point method 
	public static void main(String[] args) {
		System.out.println("Entry point method");
		Program.main();
		Program.main(10,20);

	}
	// main method with 2 arguments 
	public static void main(int a, int b) {
		System.out.println("main with 2 int arguments");

	}
	//main method with no arguments 
	public static void main() {
		System.out.println("main with no arguments");

	}

}

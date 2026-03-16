/* 
class Person{
	// fields 
	private String name; 
	private int age; 
	
	public Person() {
		this("Ketan", 32); // ctor chaining ( should be the first statement)  
		System.out.println("public Person()");
	}

	public Person(String name, int age) {
		System.out.println("public Person(String name, int age)");
		this.name = name;
		this.age = age;
	}
	public void printRecord( ) {
		System.out.println("Name : "+name);
		System.out.println("Age : "+age);
	}
}
public class Program {
	public static void main(String[] args) {
		Person p = new Person(); // paramter-less ctor is called 
		p.printRecord();
	}
}
*/
class Person{
	// fields 
	private String name; 
	private int age; 
	
	public Person() {
		this.name = "Ketan"; 
		this.age = 32; 
	}

	public Person(String name, int age) {
		this(); 
	}
	public void printRecord( ) {
		System.out.println("Name : "+name);
		System.out.println("Age : "+age);
	}
}
public class Program {
	public static void main(String[] args) {
		Person p = new Person(); // paramter-less ctor is called 
		p.printRecord();
	}
}
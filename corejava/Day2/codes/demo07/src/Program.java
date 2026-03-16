//concrete class 
import java.util.Scanner;
class Employee{
	// Fields / attributes / properties / data-members 
	private int empid; 
	private String name; 
	private double salary; 
	
	//Methods 
	public void acceptRecord( ) {
		Scanner sc = new Scanner(System.in); 
		System.out.print("Name : ");
		name = sc.next(); 
		System.out.print("Empid : ");
		empid = sc.nextInt();
		System.out.print("Salary : ");
		salary = sc.nextDouble(); 
		
	}
	public void printRecord() {
		System.out.println("Name : "+name);
		System.out.println("Empid : "+empid);
		System.out.println("Salary : "+salary);
	} 
} 
public class Program {

	public static void main(String[] args) {
		new Employee(); // anonymous instance 
	}
	public static void main2(String[] args) {
		Employee emp1 = new Employee(); 
		Employee emp2 = new Employee(); 
		Employee emp3 = new Employee(); 
		// emp1 , emp2 , emp3 -> java stack 
		// new Employee -> instance / object 
	}
	public static void main1(String[] args) {
		Employee emp = new Employee(); //reference 
		// emp : reference 
		// new Employee : Instance 
		emp.acceptRecord(); //message passing 
		emp.printRecord();

	}

}

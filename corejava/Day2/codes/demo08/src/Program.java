//concrete class 
import java.util.Scanner;
class Employee{
	// Fields / attributes / properties / data-members 
	private int empid; 
	private String name; 
	private double salary; 
	
	//Methods 
	// this = emp 
	public void acceptRecord( ) {
		Scanner sc = new Scanner(System.in); 
		System.out.print("Name : ");
		name = sc.next(); 
		System.out.print("Empid : ");
		empid = sc.nextInt();
		System.out.print("Salary : ");
		salary = sc.nextDouble(); 
		
	}
	// this = emp 
	public void printRecord() {
		System.out.println("Name : "+name);
		System.out.println("Empid : "+empid);
		System.out.println("Salary : "+salary);
	} 
} 
public class Program {

	public static void main1(String[] args) {
		Employee emp = new Employee(); //reference 
		emp.acceptRecord();  // emp.acceptRecord(emp);  
		emp.printRecord();   //emp.printRecord(emp);

	}

}

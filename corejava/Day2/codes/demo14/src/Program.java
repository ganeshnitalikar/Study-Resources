


import java.util.Calendar;
import java.util.Scanner;

class Date {
	
	private int day;
	private int month;
	private int year;
	
	 
	public Date() {
		System.out.println("public Date()");
		Calendar c = Calendar.getInstance();
		day = c.get(Calendar.DATE);
		month = c.get(Calendar.MONTH) + 1;
		year = c.get(Calendar.YEAR);
	}
	public Date(int day , int month , int year) {
		System.out.println("public Date(int day , int month , int year)");
		Calendar c = Calendar.getInstance();
		this.day = c.get(Calendar.DATE);
		this.month = c.get(Calendar.MONTH) + 1;
		this.year = c.get(Calendar.YEAR);
	}
	public void acceptDate( ) {
		Scanner sc = new Scanner(System.in); 
		System.out.print("Day : ");
		day = sc.nextInt(); 
		System.out.print("Month : ");
		month = sc.nextInt(); 
		System.out.print("Year : ");
		year = sc.nextInt(); 
	}
	public void printDate() {
		System.out.println(day + "/" + month + "/ " + year);
	}
}

public class Program {
	
	public static void main(String[] args) {
		//Date dt1 = new Date(); // on dt1 parameter-less ctor is called  
		  Date dt2 = new Date(1, 1, 2000); //on dt2 paramterized ctor will be called 
	}
	public static void main1(String[] args) {
		Date dt1 = new Date(); 
		dt1.printDate();
	}

}

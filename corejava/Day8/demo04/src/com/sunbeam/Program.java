package com.sunbeam;
class Fraction implements Comparable{
	private int n; 
	private int d;
	public Fraction(int n, int d) {
		this.n = n;
		this.d = d;
	}
	public double value( ) {
		return (double)n/d; 
	}
	@Override
	public int compareTo(Object o) {
		Fraction other = (Fraction) o;
		if(this.value() == other.value())
			return 0; 
		if(this.value() > other.value())
			return 1; 
		else 
			return -1; 
	} 
	
	
}
public class Program {

	public static void main(String[] args) {
		Fraction f1 = new Fraction(10, 10); //1
		Fraction f2 = new Fraction(20, 10); //2 
		int res = f1.compareTo("10/2"); 
		System.out.println("res : "+res);
	}

}

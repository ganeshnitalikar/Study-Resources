package com.sunbeam;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.util.Scanner;

public class Program {
	public static final String DB_DRIVER = "com.mysql.cj.jdbc.Driver"; 
	public static final String DB_URl = "jdbc:mysql://localhost:3306/test"; 
	public static final String DB_USER = "root";
	public static final String DB_PASSWORD = "manager";
	static {
		try {
			Class.forName(DB_DRIVER);
		} catch (Exception e) {
			e.printStackTrace();
			System.exit(1);
		}
		
	}
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in); 
		Connection con = null; 
		try {
			con = DriverManager.getConnection(DB_URl, DB_USER, DB_PASSWORD); 
			con.setAutoCommit(false);
			
			System.out.print("Enter the ammount to transfer : ");
			double ammount = sc.nextDouble(); 
			
			System.out.println("Enter the source Account Id : ");
			int id1 = sc.nextInt(); 
			System.out.println("Enter the dest Account Id : ");
			int id2 = sc.nextInt(); 
			
			String sql = "UPDATE accounts SET balance = balance - ? WHERE id = ?"; 
			PreparedStatement stmt = con.prepareStatement(sql); 
			stmt.setDouble(1, ammount);
			stmt.setInt(2, id1);
			int count1 = stmt.executeUpdate(); 
			
			String sql2 = "UPDATE accounts SET balance = balance + ? WHERE id = ?"; 
			PreparedStatement stmt2 = con.prepareStatement(sql2); 
			stmt2.setDouble(1, ammount);
			stmt2.setInt(2, id2);
			int count2 = stmt2.executeUpdate(); 
			
			if(count1!=1 || count2!=1)
				throw new RuntimeException("Transaction failed"); 
			else 
				System.out.println("Success");
			
			
			con.commit(); 
			
		}
		catch (Exception e) {
			e.printStackTrace();
			try {
				if(con!=null) {
					con.rollback();
				}
			} catch (Exception ex) {
				ex.printStackTrace();
			}
		}
		finally {
			try {
				if(con!=null) {
					con.close();
				}
			} catch (Exception ex) {
				ex.printStackTrace();
			}
		}
		

	}

}







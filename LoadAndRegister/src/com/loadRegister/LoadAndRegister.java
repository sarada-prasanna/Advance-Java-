package com.loadRegister;

import java.sql.Connection;
import java.sql.DriverManager;

public class LoadAndRegister
{
	public static void main(String[] args) 
	{
		try 
		{
//			Scanner sc = new Scanner(System.in);
//			System.out.println("Enter fully sql package : ");
//			Class.forName(sc.next());	
//			System.out.println("load And Register done : ");
			
			Class.forName("com.mysql.cj.jdbc.Driver");
			System.out.println("Load And Register Done : ");

			
//			Connection con1 = DriverManager.getConnection("jdbc:mysql://localhost:3306?user=root&password=root");
//			System.out.println("Connection establish-1 : ");

			Connection con2 = DriverManager.getConnection("jdbc:mysql://localhost:3306","root","root");
			System.out.println("Connection establish-2 : ");
			
			con2.close();
		}
		catch (Exception e) 
		{
			e.printStackTrace();
		}
		
	}

}

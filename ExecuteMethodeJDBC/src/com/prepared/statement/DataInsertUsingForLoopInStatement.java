package com.prepared.statement;

import java.sql.Connection;
import java.sql.DriverManager;
import java.util.Scanner;

public class DataInsertUsingForLoopInStatement
{
	public static void main(String[] args)
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter row number to be inserted : ");
		int row = sc.nextInt();
		
		System.out.println("Enter id :");
		int id = sc.nextInt();
		
		sc.nextLine();
		
		System.out.println("Enter name : ");
		String name = sc.next();
		
		System.out.println("Enter age : ");
		int age = sc.nextInt();
		
		sc.nextLine();
		
		System.out.println("Enter email : ");
		String email = sc.next();
		
		System.out.println("Enter phone number : ");
		int phone = sc.nextInt();
		
		try
		{
			Class.forName("commysql.cj.jdbc.Driver");
			Connection con = DriverManager.
					getConnection("jdbc:mysql://localhost:3306/first_jdbc","root","root");
			java.sql.Statement st = con.createStatement();
			for(int i = 1;i <= row;i++)
			{
			   st.execute("insert into student3 values("+id+",'"+name+"',"+age+",'"+email+"','"+phone+"')");
			}
			con.close();
			sc.close();
			
		} 
		catch(Exception e) 
		{
			e.printStackTrace();
		}
		
		
	}

}

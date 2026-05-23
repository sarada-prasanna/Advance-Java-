package com.prepared.statement;

import java.sql.Connection;
import java.sql.DriverManager;
import java.util.Scanner;

public class DataInsertUsingForLoopInPreparedStatement
{
	public static void main(String[] args)
	{
		Scanner sc = new Scanner(System.in);
		try
		{
			Class.forName("com.mysql.cj.jdbc.Driver");
			Connection con = DriverManager.
					getConnection("jdbc:mysql://localhost:3306/first_jdbc","root","root");
			java.sql.PreparedStatement pst = con.
					prepareStatement("insert into student2(id,name,age,email,phone) values(?,?,?,?,?)");
			
			System.out.println("Enter no. of rows to be inserted : ");
			int row = sc.nextInt();
			for(int i = 1;i<=row;i++)
			{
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
				
				pst.setInt(1, id);
				pst.setString(2, name);
				pst.setInt(3, age);
				pst.setString(4, email);
				pst.setInt(5, phone);
				
				int rows = pst.executeUpdate();
				System.out.println(rows+"row inserted ");
			}
			sc.close();
			con.close();

		} 
		catch (Exception e)
		{
			e.printStackTrace();
		}
		
	}

}
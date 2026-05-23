package com.prepared.statement;

import java.sql.Connection;
import java.sql.DriverManager;
import java.util.Scanner;

public class PreParedStatementInsertDynamicData 
{
	public static void main(String[] args) 
	{
		try 
		{
			Class.forName("com.mysql.cj.jdbc.Driver");
			Connection con= DriverManager.
					getConnection("jdbc:mysql://localhost:3306/first_jdbc","root","root");
			java.sql.PreparedStatement pst = con.
					prepareStatement("insert into student2(id,name,age,email,phone) values(?,?,?,?,?)");
			
			Scanner scanner = new Scanner(System.in);
			
			System.out.println("Enter id : ");
			int id=scanner.nextInt(); 
			scanner.nextLine();
			
			System.out.println("Enter name : ");
			String name = scanner.next();
			
			System.out.println("Enter age : ");
			int age=scanner.nextInt();
			scanner.nextLine();
			
			System.out.println("Enter email : ");
			String email = scanner.next();
			
			System.out.println("Enter phone number : ");
			int phone=scanner.nextInt();
			
			pst.setInt(1, id);
			pst.setString(2, name);
			pst.setInt(3, age);
			pst.setString(4, email);
			pst.setInt(5, phone);
			
			int row = pst.executeUpdate();
			System.out.println(row+" number of row inserted : ");
			
			con.close();
			scanner.close();
		} 
		catch(Exception e) 
		{
			e.printStackTrace();
		}
		
	}
}

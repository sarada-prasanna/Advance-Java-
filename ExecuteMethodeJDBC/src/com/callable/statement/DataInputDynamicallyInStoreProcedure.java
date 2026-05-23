package com.callable.statement;

import java.sql.Connection;
import java.sql.DriverManager;
import java.util.Scanner;

public class DataInputDynamicallyInStoreProcedure
{
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		try 
		{
			//load and register the Driver
			Class.forName("com.mysql.cj.jdbc.Driver");
			//Establish the connection 
			Connection con = DriverManager.
					getConnection("jdbc:mysql://localhost:3306/first_jdbc","root","root");
			//Create a platform 
			java.sql.CallableStatement cs = con.prepareCall("call dynamicData(?,?,?,?,?)");
			
			System.out.println("Enter id ");
			int id = sc.nextInt();
			
			sc.nextLine();
			
			System.out.println("Enter name  : ");
			String name = sc.next();
			
			System.out.println("Enter age : ");
			int age = sc.nextInt();
			
			sc.nextLine();
			
			System.out.println("Enter email : ");
			String email = sc.next();
			
			System.out.println("Enter password : ");
			String password = sc.next();
			
			//execute the query.
			cs.setInt(1, id);
			cs.setString(2, name);
			cs.setInt(3, age);
			cs.setString(4, email);
			cs.setString(5, password);
			
			int row = cs.executeUpdate();
			System.out.println(row + " rows is inserted : ");
			//close the connection.
			con.close();
			sc.close();
			
		}
		catch (Exception e) 
		{
			e.printStackTrace();
		}
		
	}

}

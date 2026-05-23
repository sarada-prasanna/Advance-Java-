package com.fetch;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;

public class FetchDataFromResultSet 
{
	public static void main(String[] args) 
	{
		try
		{
			//load and register Driver.
			Class.forName("com.mysql.cj.jdbc.Driver");
			
			//Establish the connection
			Connection con=DriverManager.getConnection("jdbc:mysql://localhost:3306/first_jdbc","root","root");
			
			//create a statement 
			java.sql.Statement st = con.createStatement();
			
			//execute the query.
			
			ResultSet rst = st.executeQuery("SELECT * FROM student");
			while(rst.next())
			{
				System.out.println("Student id       : "+rst.getInt(1));
				System.out.println("Student name     : "+rst.getString(2));
				System.out.println("Student age      : "+rst.getInt(3));
				System.out.println("Student email    : "+rst.getString(4));
				System.out.println("Student password : "+rst.getString(5));
				System.out.println("--------------------------------------");
			}
			//close the connection.
			con.close();
		} 
		catch (Exception e) 
		{
			e.printStackTrace();
		}
		
	}

}

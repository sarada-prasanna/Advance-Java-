package com.fetch;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;

public class FetchDataGetStarColumn
{
	public static void main(String[] args) 
	{
		try 
		{
			//load and register
			Class.forName("com.mysql.cj.jdbc.Driver");
			
			//Establish the connection
			Connection con=DriverManager.getConnection("jdbc:mysql://localhost:3306/first_jdbc","root","root");
			
			//create a statement 
			java.sql.Statement st = con.createStatement();
			
			//execute query.
			ResultSet rSet= st.executeQuery("select * from student");
			while(rSet.next())
			{
				System.out.println("Student id       : "+rSet.getInt("id"));
				System.out.println("Student name     : "+rSet.getString("name"));
				System.out.println("Student age      : "+rSet.getInt("age"));
				System.out.println("Student email    : "+rSet.getString("email"));
				System.out.println("Student password : "+rSet.getString("password"));
				System.out.println("-----------------------------------------------");
			}
			//close the connection.
			con.close();
			
		} catch (Exception e) {
			// TODO: handle exception
		}
		
	}

}

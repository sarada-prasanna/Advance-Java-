package com.execute;

import java.sql.Connection;
import java.sql.DriverManager;

public class InsertDeleteUpdate 
{
	public static void main(String[] args) 
	{
		try 
		{
			//load and register
			Class.forName("com.mysql.cj.jdbc.Driver");
			//Establish the connection
			Connection con=DriverManager.getConnection("jdbc:mysql://localhost:3306/first_jdbc","root","root");
			//Create a statement.
			java.sql.Statement st=con.createStatement();
			//executes the query.
			int rows = st.executeUpdate("delete from student3");
			System.out.println(rows +" rows deleted ");
			
			//close the connection.
			con.close();
		} 
		catch (Exception e) 
		{
			e.printStackTrace();
		}
		
	}

}

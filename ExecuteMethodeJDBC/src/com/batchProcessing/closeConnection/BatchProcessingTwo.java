package com.batchProcessing.closeConnection;

import java.sql.Connection;
import java.sql.DriverManager;

public class BatchProcessingTwo
{
	public static void main(String[] args) 
	{
		try
		{
			//load and register
			Class.forName("com.mysql.cj.jdbc.Driver");
			//Establish the connection
			Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/first_jdbc","root","root");
			//Create a platform
			java.sql.Statement st = con.createStatement();
	
			
			//Execute the query
			st.execute("select * from student3");
			//close the connection
			con.close();
			
			
		} 
		catch (Exception e)
		{
			e.printStackTrace();
		}
		
	}

}

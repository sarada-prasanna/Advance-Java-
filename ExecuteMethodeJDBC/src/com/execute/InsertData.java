package com.execute;

import java.sql.Connection;
import java.sql.DriverManager;

public class InsertData
{
	public static void main(String[] args) 
	{
		try 
		{
			//load and register
			Class.forName("com.mysql.cj.jdbc.Driver");
			
			//Establish the connection
			Connection con=DriverManager.getConnection("jdbc:mysql://localhost:3306/first_jdbc","root","root");
			
			//create a platform
			java.sql.Statement st=con.createStatement();
			
			//executes the query
			int row1 = st.executeUpdate("insert into student3 values(10,'abc',20,'abc@gmail.com','12345')");
			
			int row2 = st.executeUpdate("insert into student3 values(20,'xyz',21,'xyz@gmail.com','93484')");
			
			System.out.println((row1+row2)+"  rows updated : ");
			
			//close the connection.
			con.close();
		} 
		catch (Exception e) 
		{
			e.printStackTrace();
		}
		
	}

}

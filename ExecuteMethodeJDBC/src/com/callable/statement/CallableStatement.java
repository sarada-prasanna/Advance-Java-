package com.callable.statement;

import java.sql.Connection;
import java.sql.DriverManager;

public class CallableStatement
{
	public static void main(String[] args) 
	{
		try 
		{
			Class.forName("com.mysql.cj.jdbc.Driver");
			Connection con = DriverManager.
					getConnection("jdbc:mysql://localhost:3306/first_jdbc","root","root");
			System.out.println("connection ");
			java.sql.CallableStatement call1 = con.prepareCall("call insertData()");
			
			int row = call1.executeUpdate();
			System.out.println(row);
			con.close();
		} 
		catch(Exception e) 
		{
			e.printStackTrace();
		}
	}

}

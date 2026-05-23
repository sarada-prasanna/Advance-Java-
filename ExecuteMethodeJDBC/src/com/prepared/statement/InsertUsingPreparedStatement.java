package com.prepared.statement;

import java.sql.Connection;
import java.sql.DriverManager;

public class InsertUsingPreparedStatement 
{
	public static void main(String[] args)
	{
		try
		{
			Class.forName("com.mysql.cj.jdbc.Driver");
			Connection con= DriverManager.getConnection("jdbc:mysql://localhost:3306/second_jdbc","root","root");
			java.sql.PreparedStatement pst = con.prepareStatement("insert into user_details values(3,'dinga','dinga@gmail.com','12345')");
			int row = pst.executeUpdate();
			System.out.println(row+" number of rows updated : ");
			con.close();
		}
		catch (Exception e) 
		{
			e.printStackTrace();
		}
		
	}

}

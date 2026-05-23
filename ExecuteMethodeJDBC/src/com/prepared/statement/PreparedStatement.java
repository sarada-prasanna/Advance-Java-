package com.prepared.statement;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;

public class PreparedStatement
{
	public static void main(String[] args) 
	{
		try
		{
			Class.forName("com.mysql.cj.jdbc.Driver");
			Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/first_jdbc","root","root");
			java.sql.PreparedStatement pst = con.prepareStatement("select * from student2");
			boolean b = pst.execute();
			if(b)
			{
				ResultSet  rst = pst.getResultSet();
				while(rst.next())
				{
					System.out.println("Student id       : "+rst.getInt("id"));
					System.out.println("Student n        : "+rst.getString("name"));
					System.out.println("Student age      : "+rst.getInt("age"));
					System.out.println("Student email    : "+rst.getString("email"));
					System.out.println("--------------------------------------");
				}
			}
			con.close();
		} 
		catch (Exception e)
		{
			e.printStackTrace();
		}
		
	}

}

package com.fetch;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;

public class FetchUsingExecute
{
	public static void main(String[] args)
	{
		try 
		{
			Class.forName("com.mysql.cj.jdbc.Driver");
			Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/first_jdbc","root","root");
			java.sql.Statement st = con.createStatement();
			boolean b = st.execute("select * from student");
			if(b)
			{
				ResultSet rst = st.getResultSet();
				System.out.println(rst);
				while(rst.next())
				{
					System.out.println("Student id       : "+rst.getInt("id"));
					System.out.println("Student name     : "+rst.getString("name"));
					System.out.println("Student age      : "+rst.getInt("age"));
					System.out.println("Student email    : "+rst.getString("email"));
					System.out.println("Student password : "+rst.getString("password"));
					System.out.println("--------------------------------------");
				}
			}
			con.close();
		} 
		catch(Exception e) 
		{
			e.printStackTrace();
		}
		
	}

}

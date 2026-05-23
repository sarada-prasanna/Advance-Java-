package com.properties;

import java.io.File;
import java.io.FileInputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.util.Properties;


public class FetchingDataFromProperties
{
	public static void main(String[] args) 
	{
		try 
		{
			File file = new File("C:\\Users\\Sarada prasanna\\OneDrive\\Desktop\\AdvanceJava\\UnderStandingProperties\\lib\\gudu.properties");
			FileInputStream fInput = new FileInputStream(file);
			Properties properties = new Properties();
			properties.load(fInput);
			
			Class.forName(properties.getProperty("driver"));
			Connection con=DriverManager.getConnection(properties.getProperty("url"),properties);
			
			
			java.sql.Statement st = con.createStatement();
			boolean b = st.execute(properties.getProperty("select"));
			if(b)
			{
				ResultSet rst = st.getResultSet();
				System.out.println(rst);
				while(rst.next())
				{
					System.out.println("Student id       : "+rst.getInt("id"));
					System.out.println("Student n        : "+rst.getString("name"));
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

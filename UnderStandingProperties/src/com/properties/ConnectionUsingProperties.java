package com.properties;

import java.io.File;
import java.io.FileInputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.util.Properties;

public class ConnectionUsingProperties
{
	public static void main(String[] args)
	{
		try 
		{
			File file=new File("C:\\Users\\Sarada prasanna\\OneDrive\\Desktop\\AdvanceJava\\UnderStandingProperties\\lib\\dinga.properties");
			FileInputStream fin  = new FileInputStream(file);
			Properties properties = new Properties();
			properties.load(fin);
			Class.forName("com.mysql.cj.jdbc.Driver");
			Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/first_jdbc",properties);
			System.out.println("Establis connection : ");
			con.close();
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
	}
}

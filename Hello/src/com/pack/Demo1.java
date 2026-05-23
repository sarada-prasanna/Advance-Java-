package com.pack;

import java.sql.DriverManager;

public class Demo1
{
	public static void main(String[] args) 
	{
		try 
		{
			java.sql.Driver driver = new com.mysql.cj.jdbc.Driver();
			DriverManager.registerDriver(driver);
			System.out.println("Load And Register Done : ");
		}
		catch (Exception e)
		{
			e.printStackTrace();
		}
	}
}

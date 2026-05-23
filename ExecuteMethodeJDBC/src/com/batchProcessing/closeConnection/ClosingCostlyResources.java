package com.batchProcessing.closeConnection;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;

public class ClosingCostlyResources 
{
	public static void main(String[] args)
	{
		Connection con = null;
		java.sql.PreparedStatement pst = null;
		ResultSet rst = null;
		try 
		{
			//load and register Driver.
			Class.forName("com.mysql.cj.jdbc.Driver");
			
			//Establish the connection
			con=DriverManager.getConnection("jdbc:mysql://localhost:3306/first_jdbc","root","root");
			
			//create a statement 
			pst=con.prepareStatement("select * from student");
			
			//execute the query.
			rst = pst.executeQuery();
			while(rst.next())
			{
				System.out.println("Student id       : "+rst.getInt(1));
				System.out.println("Student name     : "+rst.getString(2));
				System.out.println("Student age      : "+rst.getInt(3));
				System.out.println("Student email    : "+rst.getString(4));
				System.out.println("Student password : "+rst.getString(5));
				System.out.println("--------------------------------------");
			}
		} 
		catch(Exception e)
		{
			e.printStackTrace();
		}
		finally
		{
			try 
			{
				if(rst != null)
				{
					rst.close();
					System.out.println("Result set closed : ");
				}
				if(pst != null)
				{
					pst.close();
					System.out.println("Prepared Statement close : ");
				}
				if(con != null)
				{
					con.close();
					System.out.println("Connection close ");
				}
			} 
			catch(Exception e2) 
			{
				e2.printStackTrace();
			}
			
		}
		
	}

}

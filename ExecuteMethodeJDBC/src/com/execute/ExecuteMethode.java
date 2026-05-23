package com.execute;

import java.sql.Connection;
import java.sql.DriverManager;

public class ExecuteMethode
{
	public static void main(String[] args)
	{
		try 
		{
			//load and register
			Class.forName("com.mysql.cj.jdbc.Driver");
			
			//Establish the connection.
			
		    Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/first_jdbc","root","root");
		    
		    //Create a platform
		    java.sql.Statement st = con.createStatement();
		    
		    //Executes the query.
		    
		    int rows = st.executeUpdate("update student set name ='Hero' where age=20");
		    System.out.println(rows+" rows got affected : ");
		    
		    //close the connection.
		    con.close();
		} 
		catch(Exception e) 
		{
			e.printStackTrace();
		}
	}

}

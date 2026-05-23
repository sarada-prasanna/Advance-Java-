package com.batchProcessing.closeConnection;

import java.sql.Connection;
import java.sql.DriverManager;
import java.util.Arrays;

public class BatchProcessing
{
	public static void main(String[] args)
	{
		try 
		{
			//load and register the driver
			Class.forName("com.mysql.cj.jdbc.Driver");
			
			//Establish the connection
			Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/first_jdbc","root","root");
			
			//create a platform
			java.sql.Statement st = con.createStatement();
			
			//Execute the query
			st.addBatch("update student3 set name='abcd' where age>20");
			st.addBatch("insert into student3 values(456,'dumbo',8,'dumbo@gamil.com','elephant')");
			st.addBatch("delete from student3 where age=35");
			
			int[] rows=st.executeBatch();
			System.out.println(Arrays.toString(rows));
			
			//close the connection
			con.close();
		}
		catch (Exception e) 
		{
			e.printStackTrace();
		}
	}

}

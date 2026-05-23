package com.batch.processing;

import java.sql.Connection;
import java.sql.DriverManager;
import java.util.Arrays;
import java.util.Scanner;

public class BatchProcessingUsingPrepareStatemnt
{
	public static void main(String[] args) 
	{
		try
		{
			//Load and register the Driver.
			Class.forName("com.mysql.cj.jdbc.Driver");
			//Establish the connection 
			Connection con = DriverManager.
					getConnection("jdbc:mysql://localhost:3306/first_jdbc","root","root");
			//Create a statement.
			java.sql.PreparedStatement pst = con.
					prepareStatement("insert into student2(id,name,age,email,phone) values(?,?,?,?,?)");
            Scanner scanner = new Scanner(System.in);
			System.out.println("Enter number of rows : ");
			int row = scanner.nextInt();
			scanner.nextLine();
			
			for(int i = 1;i<=row;i++)
			{
				System.out.println("Enter id : ");
				int id=scanner.nextInt(); 
				scanner.nextLine();
				
				System.out.println("Enter name : ");
				String name = scanner.next();
				
				System.out.println("Enter age : ");
				int age=scanner.nextInt();
				scanner.nextLine();
				
				System.out.println("Enter email : ");
				String email = scanner.next();
				
				System.out.println("Enter phone number : ");
				int phone=scanner.nextInt();
				
				//set value manually.
				pst.setInt(1, id);
				pst.setString(2, name);
				pst.setInt(3, age);
				pst.setString(4, email);
				pst.setInt(5, phone);
				
				//store the value in batch 
				pst.addBatch();
				System.out.println("Data is inserted  : ");
			}
			//execute the query.
			int[] n = pst.executeBatch();
			System.out.println(Arrays.toString(n));
			con.close();
			scanner.close();
		}
		catch(Exception e) 
		{
			e.printStackTrace();
		}
	}
}

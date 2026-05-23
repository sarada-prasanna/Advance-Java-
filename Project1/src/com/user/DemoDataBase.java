package com.user;

import java.sql.Connection;
import java.sql.DriverManager;
import java.util.Scanner;

public class DemoDataBase 
{
	public static void insertData(java.sql.Statement st,Scanner sc)
	{
		try
		{
			System.out.println("Enter your id : ");
			int id = sc.nextInt();
			
			sc.nextLine();
			System.out.println("Enter name : ");
			String name = sc.nextLine(); 
			
			System.out.println("Enter email : ");
			String email = sc.nextLine();
			
			System.out.println("Enter user password : ");
			String password=sc.nextLine();
			
			st.execute("insert into user values("+id+",'"+name+"','"+email+"','"+password+"')");
			System.out.println("Data insert successfully : ");
			
			
		}
		catch(Exception e) 
		{
			e.printStackTrace();
		}
	}
	public static void deleteData(java.sql.Statement st,Scanner sc) 
	{
		try
		{
			System.out.println("Enter id,Which id To Be Deleted : ");
			int id = sc.nextInt();
			st.execute("delete from user where id = "+id);
			System.out.println("Data delete successfully : ");
		} 
		catch(Exception e) 
		{
			e.printStackTrace();
		}
	}
	public static void updateData(java.sql.Statement st,Scanner sc) 
	{
		System.out.println("1 : update name ");
		System.out.println("2 : update email ");
		System.out.println("3 : update password ");
		System.out.println("4 : update all ");
		int check = sc.nextInt();
		sc.nextLine();
		switch(check)
		{
		       case 1:
		    	  try 
		    	  {
		    		   System.out.println("Enter id to be update : ");
			    	   int id = sc.nextInt();
			    	   sc.nextLine();
			    	   System.out.println("Enter user name : ");
			    	   String name = sc.nextLine();
			    	   st.execute("update user set name ='"+name+"' where id = "+id);
			    	   System.out.println("Name update successfully : ");
				  } 
		    	  catch(Exception e)
		    	  {
					e.printStackTrace();
				  }
		    	  break;
		    	  
		       case 2:
		    	   try
		    	   {
		    		   System.out.println("Enter id to be update : ");
		    		   int id = sc.nextInt();
		    		   sc.nextLine();
		    		   System.out.println("Enter email : ");
		    		   String email = sc.nextLine();
		    		   st.execute("update user set email = '"+email+"' where id = "+id);
		    		   System.out.println("Email update successfully : ");
				   } 
		    	   catch(Exception e) 
		    	   {
					  e.printStackTrace();
				   }
		    	   break;
		    	   
		       case 3:
		    	   try
		    	   {
		    		   System.out.println("Enter id to be update : ");
		    		   int id = sc.nextInt();
		    		   sc.nextLine();
		    		   System.out.println("Enter password :");
		    		   String password = sc.nextLine();
		    		   
		    		   st.execute("upadte user set password = '"+password+"' where id = "+id);
		    		   System.out.println("Password update successfully : ");
				   }
		    	   catch(Exception e) 
		    	   {
		    		   e.printStackTrace();
				   }
		    	   break;
		    	   
		       case 4:
		    	  try
		    	  {
		    		   System.out.println("Enter id to be update : ");
			    	   int id = sc.nextInt();
			    	   sc.nextLine();
			    	   System.out.println("Enter name : ");
			    	   String name = sc.nextLine();
			    	   System.out.println("Enter email : ");
			    	   String email = sc.nextLine();
			    	   System.out.println("Enter password : ");
			    	   String password = sc.nextLine();
			    	   
			    	   st.execute("update user set name='"+name+"',email='"+email+"',password='"+password+"' where id = "+id);
			    	   System.out.println("update name email and password successfully : ");
				  }
		    	  catch(Exception e)
		    	  {
					e.printStackTrace();
				  }
		    	  break;
		    	   
		    	default:
		    		System.out.println("Invalid choice : ");
		    		break;	   
		}
	}
	public static void main(String[] args) 
	{
		try
		{
			Class.forName("com.mysql.cj.jdbc.Driver");
			Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/assignment2","root","root");
			java.sql.Statement st=con.createStatement();
			
			Scanner sc = new Scanner(System.in);
			System.out.println("****HOME PAGE****");
			System.out.println("Select An Operation To Executes Query : ");
			System.out.println("Press 1 : To Insert Data : ");
			System.out.println("Press 2 : To Delete Data : ");
			System.out.println("Press 3 : To Update Data : ");
			
			int choice = sc.nextInt();
			switch(choice)
			{
			      case 1:
			    	  insertData(st,sc);
			    	  break;
			    	  
			      case 2:
			    	  deleteData(st,sc);
			    	  break;
			    	  
			      case 3:
			    	  updateData(st,sc);
			    	  break;
			    	  
				default:
					System.out.println("Invalid Number Input : ");
					break;
			}
			con.close();
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
		
	}

}

package pack3;

import java.sql.Connection;
import java.sql.DriverManager;
import java.util.Scanner;

public class InsertDynamically
{
	public static void main(String[] args) 
	{
		try
		{
			//Load And Register Driver
			Class.forName("com.mysql.cj.jdbc.Driver");
			
			//Establish the connection.
			Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/first_jdbc","root","root");
			
			
			//Create a platform to execute the query.
			java.sql.Statement st = con.createStatement();
			
			//Executes the query
			Scanner sc = new Scanner(System.in);
			System.out.println("Enter id : ");
			int id = sc.nextInt();
			
			sc.nextLine();
			System.out.println("Enter name : ");
			String name = sc.nextLine();
			
			System.out.println("Enter age : ");
			int age = sc.nextInt();
			
			sc.nextLine();
			System.out.println("Enter email : ");
			String email = sc.nextLine(); 
			
			System.out.println("Enter your password : ");
			String password = sc.nextLine();
			
			st.execute("insert into student3 values("+id+",'"+name+"',"+age+",'"+email+"','"+password+"')");
			
			System.out.println("Executed successfully : ");
			//close the connection.
			con.close();
			sc.close();
			
		} 
		catch(Exception e) 
		{
			e.printStackTrace();
		}
		
		
		
	}

}

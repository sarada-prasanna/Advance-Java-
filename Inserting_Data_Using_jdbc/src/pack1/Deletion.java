package pack1;

import java.sql.Connection;
import java.sql.DriverManager;

public class Deletion 
{
	public static void main(String[] args) 
	{
		try
		{
			//load and register.
			Class.forName("com.mysql.cj.jdbc.Driver");
			
			//Establish the connection.
			Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306","root","root");
			
			//create a platform.
			java.sql.Statement st = con.createStatement();
			
			//Execute the query.
			st.execute("delete from first_jdbc.student where id=4");
			System.out.println("executed : ");
			
			//Close the connection.
			con.close();
		} 
		catch(Exception e) 
		{
			e.printStackTrace();
		}
		
	}

}

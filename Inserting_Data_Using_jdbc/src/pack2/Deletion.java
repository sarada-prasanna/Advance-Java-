package pack2;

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
			Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/first_jdbc","root","root");
			
			//create a platform.
			java.sql.Statement st = con.createStatement();
			
			//Executes the connection.
			st.execute("delete from student2 where id = 4");
			System.out.println("Executes successfully : ");
			
			//Close the connection.
			con.close();
		} 
		catch(Exception e) 
		{
			e.printStackTrace();
		}
	}
}

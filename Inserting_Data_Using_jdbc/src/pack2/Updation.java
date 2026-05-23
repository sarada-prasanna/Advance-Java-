package pack2;

import java.sql.Connection;
import java.sql.DriverManager;


public class Updation 
{
	public static void main(String[] args) 
	{
		try 
		{
			//load and register
			Class.forName("com.mysql.cj.jdbc.Driver");
			
			//Establish the connection
			Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/first_jdbc","root","root");
			
			//Create a platform.
			java.sql.Statement st= con.createStatement();
			
			//Executes the query.
			st.execute("update  student2 set name = 'Adarsh Kumar' where id = 3");
			System.out.println("Executes successfully : ");
			
			//close the connection.
			con.close();
		} 
		catch(Exception e) 
		{
			e.printStackTrace();
		}
	}
}

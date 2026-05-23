package pack2;

import java.sql.Connection;
import java.sql.DriverManager;

public class Insertion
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
			
			st.execute("insert into student2 values(1,'sarada',20,'sarada@76',912345678)");
			st.execute("insert into student2 values(2,'jayant',20,'jayanta@56',91245678)");
			st.execute("insert into student2 values(3,'adarsh',21,'adarsh@76',98995678)");
			st.execute("insert into student2 values(4,'rakesh',22,'rakesh@86',91229778)");
			st.execute("insert into student2 values(5,'kamaljeet',20,'kamal@76',912375778)");

			System.out.println("Executed successfull : ");
			
			//close the connection.
			con.close();
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
		
	}

}

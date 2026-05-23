package pack1;

import java.sql.Connection;
import java.sql.DriverManager;

public class Insertion
{
	public static void main(String[] args)
	{
		try 
		{
			//load and register
			Class.forName("com.mysql.cj.jdbc.Driver");
			
			
			//Establish the connection.
			Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306","root","root");
			
			//create a platform.
			java.sql.Statement st = con.createStatement();
			
			//execute a query.
			st.execute("insert into first_jdbc.student values(1,'dinga',20,'dinga@12345','dinga123')");
			st.execute("insert into first_jdbc.student values(2,'jayanta',20,'jayanta@123','1234')");
		    st.execute("insert into first_jdbc.student values(3,'kamaljeet',21,'kamal@1245','km@123')");			st.execute("insert into first_jdbc.student values(4,'Adarsh',22,'Adarsh@12345','ad123')");
			st.execute("insert into first_jdbc.student values(5,'gudu',20,'gudu@12345','1236')");
			st.execute("insert into first_jdbc.student values(6,'nana',20,'nana@12345','d@123')");
	

			System.out.println("executed successfully : ");
			//close the connection.
			con.close();
		} 
		catch(Exception e)
		{
			e.printStackTrace();
		}
		
	}

}

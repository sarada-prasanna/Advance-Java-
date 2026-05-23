package emailPassword;

import java.sql.Connection;
import java.sql.DriverManager;

public class InsertData
{
	public static void main(String[] args)
	{
		try 
		{
			//Load and register driver
			Class.forName("com.mysql.cj.jdbc.Driver");
			//establish the connection.
			Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/second_jdbc","root","root");
			//create a platform
			java.sql.Statement st=con.createStatement();
			//execute the query
			st.execute("insert into user_details values(1,'sarada','sarada@gmail.com','123456')");
			st.execute("insert into user_details values(2,'gudu','gudu@gmail.com','6464')");
			System.out.println("Executed successfully ");

			//close the connection
			con.close();
		} 
		catch(Exception e) 
		{
			e.printStackTrace();
		}
		
	}

}

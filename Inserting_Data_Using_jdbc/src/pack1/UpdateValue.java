package pack1;

import java.sql.Connection;
import java.sql.DriverManager;

public class UpdateValue
{
	public static void main(String[] args) 
	{
		try
		{
			Class.forName("com.mysql.cj.jdbc.Driver");
			Connection con1 = DriverManager.getConnection("jdbc:mysql://localhost:3306","root","root");
			
			java.sql.Statement  st1 = con1.createStatement();
			st1.execute("update first_jdbc.student set name='abcd' where id=4");
			System.out.println("executed : ");
			
			con1.close();
		} 
		catch(Exception e)
		{
			e.printStackTrace();
		}
		
	}

}

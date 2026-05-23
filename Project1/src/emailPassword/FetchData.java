package emailPassword;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.util.Scanner;

public class FetchData 
{
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		System.out.println(" ");
		System.out.println("Enter email : ");
		String email = sc.next();
		System.out.println("Enter password : ");
		String password = sc.next();
		try 
		{
			Class.forName("com.mysql.cj.jdbc.Driver");
			Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/second_jdbc","root","root");
			java.sql.Statement st = con.createStatement();
			
			ResultSet rst = st.executeQuery("select * from user_details where  email = '"+email+"' AND password = '"+password+"'");
			if(rst.next())
			{
				System.out.println("login successfully : ");
				System.out.println("-----fetch data---------");
				System.out.println("Student id       : "+rst.getInt("id"));
				System.out.println("Student name     : "+rst.getString("name"));
				System.out.println("Student email    : "+rst.getString("email"));
				System.out.println("Student password : "+rst.getString("password"));
				System.out.println("-----------------------------------------------");
			}
			else
			{
				rst = st.executeQuery("select * from user_details where email = '"+email+"'");
				if(rst.next())
				{
					System.out.println("Enter email "+email+" is correct : ");
					System.out.println("password is incorrect : ");
				}
				else 
				{
					System.out.println("Email is incorrect : ");
				}
			}
			con.close();
			sc.close();
			
		} 
		catch(Exception e) 
		{
			e.printStackTrace();
		}
		
	}

}

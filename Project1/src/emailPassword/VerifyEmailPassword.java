package emailPassword;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.util.Scanner;

public class VerifyEmailPassword
{
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter email : ");
		String emilFromLoginPage = sc.next();
		
		System.out.println("Enter Password :");
		String passwordFromLoginPage = sc.next();
		
		try 
		{
			Class.forName("com.mysql.cj.jdbc.Driver");
			Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/first_jdbc","root","root");
			java.sql.Statement st = con.createStatement();
			ResultSet rst = st.executeQuery("select * from student where email = '"+emilFromLoginPage+"'");
			if(rst.next())
			{
				String passwordFromDB = rst.getString("password");
				if(passwordFromLoginPage.equals(passwordFromDB))
				{
					System.out.println("welcome to the login page : ");
				}
				else
				{
					System.out.println("Invalid password : ");
				}
			}
			else 
			{
				System.out.println("Invalid Email : ");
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

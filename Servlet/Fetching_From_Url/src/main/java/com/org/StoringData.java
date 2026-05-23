package com.org;

import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;

import javax.servlet.Servlet;
import javax.servlet.ServletConfig;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;

public class StoringData implements Servlet
{

	@Override
	public void destroy() {
		// TODO Auto-generated method stub
		
	}

	@Override
	public ServletConfig getServletConfig() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public String getServletInfo() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public void init(ServletConfig arg0) throws ServletException {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void service(ServletRequest request, ServletResponse response) throws ServletException, IOException
	{
		
		String name = request.getParameter("name");
		String age  = request.getParameter("age");
		String email= request.getParameter("email");
		String password = request.getParameter("password");
		try
		{
			//Load and Register The Driver
			Class.forName("com.mysql.cj.jdbc.Driver");
			//Establish The connection
			Connection connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/servlet1","root","root");
			//Create a platform		
			
			
			java.sql.Statement statement = connection.createStatement();
			statement.execute("insert into user(name,age,email,password) values('"+name+"','"+age+"','"+email+"','"+password+"')");
//			PreparedStatement preparedStatement = connection.
//					prepareStatement("insert into user(name,age,email,password) values(?,?,?,?)");
//			
//			preparedStatement.setString(1, name);
//			preparedStatement.setString(2, age);
//			preparedStatement.setString(3, email);
//			preparedStatement.setString(4, password);
//			
//			int rowAffected = preparedStatement.executeUpdate();
//			
//			System.out.println(rowAffected +" number of rows affected");
			
			//close the connection
			connection.close();
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
		
	}
	
}

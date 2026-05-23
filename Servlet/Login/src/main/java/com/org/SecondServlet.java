package com.org;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import javax.servlet.Servlet;
import javax.servlet.ServletConfig;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;


public class SecondServlet implements Servlet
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
		PrintWriter out = response.getWriter();
		response.setContentType("text/html");
		out.println("<a href='second'><button>Search</button></a>");
		try 
		{
			Class.forName("com.mysql.cj.jdbc.Driver");
			Connection connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/login_register","root","root");
			PreparedStatement statement = connection.prepareStatement("select * from record");
			
			ResultSet rst = statement.executeQuery();
			while(rst.next())
			{
				out.println("<h1>id:"+rst.getString("id")+"</h1>");
				out.println("<h1>name:"+rst.getString("name")+"</h1>");
				out.println("<h1>age:"+rst.getString("age")+"</h1>");
				out.println("<h1>email:"+rst.getString("email")+"</h1>");
				out.println("<h1>password:"+rst.getString("password")+"</h1>");
				out.println("<hr/>");

			}
			connection.close();
		} 
		catch (Exception e) 
		{
			// TODO: handle exception
			e.printStackTrace();
		}
		
	}

}

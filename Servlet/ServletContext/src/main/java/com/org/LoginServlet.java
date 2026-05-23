package com.org;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import javax.servlet.GenericServlet;
import javax.servlet.ServletContext;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;


public class LoginServlet extends GenericServlet
{

	@Override
	public void service(ServletRequest request, ServletResponse response) throws ServletException, IOException 
	{
		String email = request.getParameter("email");
		String password = request.getParameter("password");
		
		PrintWriter out = response.getWriter();
		response.setContentType("text/html");
		
		ServletContext context = getServletContext();
		String driverName = context.getInitParameter("driverName");
		String url    = context.getInitParameter("url");
		String user   = context.getInitParameter("userName");
		String pwd    = context.getInitParameter("userPassword");
 		
		try
		{
			Class.forName(driverName);
			Connection connection = DriverManager.getConnection(url,user,pwd);
			PreparedStatement pst = connection.prepareStatement("select * from record where email = ? and password = ?");
			pst.setString(1, email);
			pst.setString(2, password);
			ResultSet rst = pst.executeQuery();
			if(rst.next())
			{
				out.println("<h1>Welcome To Home</h1>");
			}
			else 
			{
				out.println("<h1>Invalid Email And Password</h1>");
			}
			connection.close();
			
		} 
		catch(Exception e) 
		{
			e.printStackTrace();
		}
	}

}

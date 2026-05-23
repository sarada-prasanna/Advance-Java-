package com.org;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/register")
public class FirstRequest extends HttpServlet
{
	@Override
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException
	{
		String name = request.getParameter("name");
		String regdNo = request.getParameter("regdNo");
		String email = request.getParameter("email");
		String password = request.getParameter("password");
		
		PrintWriter out = response.getWriter();
		response.setContentType("text/html");
		
		out.println("<h1>Student Name : "+name+"</h1>");
		out.println("<h1>Student regdNo :"+regdNo+"</h1>");
		out.println("<h1>Student email "+email+"</h1>");
		out.println("<h1>Student password : "+password+"</h1>");
	}
}

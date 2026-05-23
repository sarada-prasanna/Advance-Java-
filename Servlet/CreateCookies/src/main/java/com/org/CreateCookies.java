package com.org;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.Cookie;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/create")
public class CreateCookies extends HttpServlet
{
	@Override
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException 
	{
		Cookie c1 =new Cookie("name","dinga");
		c1.setMaxAge(2000);
		
		Cookie c2 = new Cookie("age","20");

		Cookie c3 = new Cookie("email", "dinga@gmail.com");
		c3.setMaxAge(2000);

		Cookie c4 = new Cookie("password", "12345");
		c4.setMaxAge(2000);

		
		response.addCookie(c1);
		response.addCookie(c2);
		response.addCookie(c3);
		response.addCookie(c4);
		
		PrintWriter out = response.getWriter();
		response.setContentType("text/html");
		out.println("<h1>Cookies add Successfully</h1>");
	}
}

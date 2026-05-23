package com.org;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/login")
public class login extends HttpServlet
{
	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException
	{
		String email = req.getParameter("email");
		String password = req.getParameter("password");
		
		PrintWriter out = resp.getWriter();
		resp.setContentType("text/html");
		
		if(email.equals("admin@gmail.com") && password.equals("admin"))
		{
			out.println("<h1 style='color:green; text-align:center;'>WelCome To Home Page</h1>");
			out.println("<h1><a href='inbox'>Inbox</a></h1>");
			out.println("<h1><a href='send'>Send</a></h1>");
		}
		else 
		{
			RequestDispatcher rd = req.getRequestDispatcher("home");
			rd.forward(req, resp);
		}
	}
}

package com.org;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.Cookie;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

@WebServlet("/login")
public class Home extends HttpServlet
{
	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException 
	{
		String email = req.getParameter("email");
		String password = req.getParameter("password");
		
		PrintWriter out = resp.getWriter();
		resp.setContentType("text/html");
		
		
		if("admin@gmail.com".equals(email) && "admin".equals(password))
		{
//			Cookie c1 = new Cookie("email", email);
//			c1.setMaxAge(0);
//			Cookie c2 = new Cookie("password", password);
//			c2.setMaxAge(0);
//			
//			resp.addCookie(c1);
//			resp.addCookie(c2);
//			
			
			HttpSession session = req.getSession();
			session.setAttribute("email", email);
			session.setAttribute("password", password);
			
			out.println("<h1 style='text-align:center;'>Welcome To Home Page</h1>");
			out.println("<nav style='display:flex; flex-direction:row; justify-content:space-between; align-item:center; background-color:green;'>"
					+ "<div style='width:200px; margin:10px; background-color:#f0f0f0f; text-align:center;'><a href='index.html' style='color:white; '>Home</a></div>"
					+ "<div style='width:200px; margin:10px; background-color:#f0f0f0f; text-align:center;'><a href='laptop' style='color:white; '>Laptop</a></div>"
					+ "<div style='width:200px; margin:10px; background-color:#f0f0f0f; text-align:center;'><a href='mobile' style='color:white; '>Mobile</a></div>"
					+ "<div style='width:200px; margin:10px; background-color:#f0f0f0f; text-align:center;'><a href='logout' style='color:white; '>LogOut</a></div>"
					+ "</nav>");
		}
		else 
		{
			RequestDispatcher rd = req.getRequestDispatcher("index.html");
			rd.include(req, resp);
			
		}
	}
}

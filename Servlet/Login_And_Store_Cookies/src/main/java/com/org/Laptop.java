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

@WebServlet("/laptop")
public class Laptop extends HttpServlet
{
	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException
	{
		
		HttpSession session = req.getSession();
		
		PrintWriter out = resp.getWriter();
		resp.setContentType("text/html");
		if(session != null)
		{
			
			out.println("<h1 style='text-align:center;'>Welcome To Laptop Page</h1>");
			out.println("<nav style='display:flex; flex-direction:row; justify-content:space-between; align-item:center; background-color:green;'>"
					+ "<div style='width:200px; margin:10px; background-color:#f0f0f0f; text-align:center;'><a href='index.html' style='color:white; '>Home</a></div>"
					+ "<div style='width:200px; margin:10px; background-color:#f0f0f0f; text-align:center;'><a href='laptop' style='color:white; '>Laptop</a></div>"
					+ "<div style='width:200px; margin:10px; background-color:#f0f0f0f; text-align:center;'><a href='mobile' style='color:white; '>Mobile</a></div>"
					+ "<div style='width:200px; margin:10px; background-color:#f0f0f0f; text-align:center;'><a href='logout' style='color:white; '>LogOut</a></div>"
					+ "</nav>");
			out.println("<img src='./image/laptop2.webp' alt='' width='300px' height='300px' />");
			out.println("<img src='./image/laptop5.webp' alt='' width='300px' height='300px' />");
			out.println("<img src='./image/laptop6.webp' alt='' width='300px' height='300px' />");
			out.println("<img src='./image/laptop7.webp' alt='' width='300px' height='300px' />");
			out.println("<img src='./image/laptop9.webp' alt='' width='300px' height='300px' />");
			out.println("<img src='./image/laptop8.webp' alt='' width='300px' height='300px' />");
		}
		else 
		{
			RequestDispatcher rd = req.getRequestDispatcher("index.html");
			rd.forward(req, resp);
		}
	}
}

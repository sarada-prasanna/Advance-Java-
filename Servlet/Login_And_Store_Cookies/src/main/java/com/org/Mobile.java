package com.org;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.concurrent.LinkedTransferQueue;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

@WebServlet("/mobile")
public class Mobile extends HttpServlet
{
	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException
	{
		PrintWriter out = resp.getWriter();
		resp.setContentType("text/html");
		
		HttpSession session = req.getSession();
		if(session != null)
		{
			out.println("<h1 style='text-align:center;'>Welcome To Mobile Page</h1>");
			out.println("<nav style='display:flex; flex-direction:row; justify-content:space-between; align-item:center; background-color:green;'>"
					+ "<div style='width:200px; margin:10px; background-color:#f0f0f0f; text-align:center;'><a href='index.html' style='color:white; '>Home</a></div>"
					+ "<div style='width:200px; margin:10px; background-color:#f0f0f0f; text-align:center;'><a href='laptop' style='color:white; '>Laptop</a></div>"
					+ "<div style='width:200px; margin:10px; background-color:#f0f0f0f; text-align:center;'><a href='mobile' style='color:white; '>Mobile</a></div>"
					+ "<div style='width:200px; margin:10px; background-color:#f0f0f0f; text-align:center;'><a href='logout' style='color:white; '>LogOut</a></div>"
					+ "</nav>");
			out.println("<img src='./image/phone3.jpg' alt='' width='300px' height='300px' />");
			out.println("<img src='./image/phone10.webp' alt='' width='300px' height='300px' />");
			out.println("<img src='./image/phone6.webp' alt='' width='300px' height='300px' />");
			out.println("<img src='./image/phone7.webp' alt='' width='300px' height='300px' />");
			out.println("<img src='./image/phone9.webp' alt='' width='300px' height='300px' />");
			out.println("<img src='./image/phone3.jpg' alt='' width='300px' height='300px' />");
		}
		else 
		{
			RequestDispatcher rd = req.getRequestDispatcher("index.html");
			rd.forward(req, resp);
		}
	}
}

package com.org;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

@WebServlet("/usercaptch")
public class UserCaptch extends HttpServlet
{
	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException 
	{
		String userCaptch = req.getParameter("userCaptch");
		
		HttpSession session = req.getSession();
		String  attribute = (String)session.getAttribute("generateCaptch");
		
		PrintWriter out = resp.getWriter();
		resp.setContentType("text/html");
		if(userCaptch.equals(attribute))
		{
			out.println("<h1>Welcome to home page</h1>");
		}
		else 
		{
			out.println("<h1>Invalid captch</h>");
			RequestDispatcher rd = req.getRequestDispatcher("generate");
			rd.include(req, resp);
 		}
	}
}

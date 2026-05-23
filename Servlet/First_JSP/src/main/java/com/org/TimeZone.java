package com.org;

import java.io.IOException;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

public class TimeZone extends HttpServlet
{
	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException 
	{
		while(true)
		{
			long milli_second = System.currentTimeMillis();
			int seconds = (int) (milli_second / 1000) % 60;
			int minutes = (int) (milli_second / 1000) / 60;
			
			req.setAttribute("minutes", minutes);
			req.setAttribute("seconds", seconds);
			
			RequestDispatcher rd = req.getRequestDispatcher("Test.jsp");
			rd.forward(req, resp);
			
			try
			{
				Thread.sleep(1000);
			}
			catch(InterruptedException e) 
			{
				Thread.currentThread().interrupt();
			}
		}
	}
}

package com.org.futurePrediction;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.Random;

import javax.servlet.Servlet;
import javax.servlet.ServletConfig;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;

public class FutureServlet implements Servlet
{

	@Override
	public void destroy()
	{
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
		String[] arr= {
				"You will become rich this year.",
				"Soon you purches a car",
				"You will proud your self",
		};
		Random random = new Random();
		int index = random.nextInt(arr.length-1);
		
		PrintWriter out = response.getWriter();
		response.setContentType("text/html");
		out.println("<html>"
			      +"<head>"
			      +"</head>"
			      +"<body>"
			      +"<h1 style='color:green; text-align:center; background-color:yellow'>"
			      +arr[index]
			      +"</h1>"
			      +"</body>"
			      +"</html>");
	System.out.println("It's working :");	
	}
	
}























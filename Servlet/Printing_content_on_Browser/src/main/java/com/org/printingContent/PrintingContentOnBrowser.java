package com.org.printingContent;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.Servlet;
import javax.servlet.ServletConfig;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;

public class PrintingContentOnBrowser implements Servlet
{

	@Override
	public void destroy() {
		// TODO Auto-generated method stub
		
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
		PrintWriter out = response.getWriter();
		response.setContentType("text/html");
		out.println("<html>"
				      +"<head>"
				      +"</head>"
				      +"<body>"
				      +"<h1 style='color:white; text-align:center; background-color:red'>"
				      +"Hey You Have seen Magic"
				      +"</h1>"
				      +"<a href='index.html' style='color:green; text-align:center; background-color:yello'>"
				      +"<button>Home</button>"
				      +"</a>"
				      +"</body>"
				      +"</html>");
		System.out.println("It's working :");
		
	}

}












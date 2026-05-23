package com.org;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.GenericServlet;
import javax.servlet.ServletConfig;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;

public class ServletConfigExample extends GenericServlet
{

	@Override
	public void service(ServletRequest request, ServletResponse response) throws ServletException, IOException
	{
		PrintWriter out = response.getWriter();
		response.setContentType("text/html");
		
		ServletConfig config = getServletConfig();
		
		String image1 = config.getInitParameter("phone1");
		String image2 = config.getInitParameter("phone2");
		String image3 = config.getInitParameter("phone3");
		
		String image1Name = config.getInitParameter("phone1Name");
		String image2Name = config.getInitParameter("phone2Name");
		String image3Name = config.getInitParameter("phone3Name");
		
		out.println(
				"<div style='border:2px solid black; margin:30px;'>"
				+ "<img src='"+image1+"'>"
						+ "<h3>"+image1Name+"+</h3>"
				+ "</div>");
		out.println("<hr>");
		out.println(
				"<div style='border:2px solid black; margin:30px;'>"
				+ "<img src='"+image2+"'>"
						+ "<h3>"+image2Name+"+</h3>"
				+ "</div>");
		out.println("<hr>");
		out.println(
				"<div style='border:2px solid black; margin:30px;'>"
				+ "<img src='"+image3+"'>"
						+ "<h3>"+image3Name+"+</h3>"
				+ "</div>");
		out.println("<hr>");


	}

}

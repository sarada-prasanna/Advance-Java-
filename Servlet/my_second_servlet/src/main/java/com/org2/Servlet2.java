package com.org2;

import java.io.IOException;

import javax.servlet.Servlet;
import javax.servlet.ServletConfig;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;

public class Servlet2 implements Servlet
{
	static
	{
		System.out.println("Load the second servlet class");
	}
	{
		System.out.println("Instantiation of second servlet class");
	}

	@Override
	public void destroy() 
	{
		System.out.println("Second servlet destroyed methode is executed ");
	}

	@Override
	public ServletConfig getServletConfig() 
	{
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public String getServletInfo() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public void init(ServletConfig arg0) throws ServletException
	{
		System.out.println("Initialisation of second servlet class");
	}

	@Override
	public void service(ServletRequest arg0, ServletResponse arg1) throws ServletException, IOException 
	{
		System.out.println("second servlet service methode is executed ");
	}
	
}

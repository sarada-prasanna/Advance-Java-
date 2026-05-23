package com.org2;

import java.io.IOException;

import javax.servlet.Servlet;
import javax.servlet.ServletConfig;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;

public class Servlet1 implements Servlet
{
	static
	{
		System.out.println("Load the  first Servlet Class has been done");
	}
	{
		System.out.println("first servlet class  Insantiated ");
	}

	@Override
	public void destroy()
	{
		System.out.println("Destroyed the first servlet ");
	}

	@Override
	public ServletConfig getServletConfig() 
	{
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public String getServletInfo()
	{
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public void init(ServletConfig arg0) throws ServletException
	{
		System.out.println("first servlet class Initialisation ");
	}

	@Override
	public void service(ServletRequest arg0, ServletResponse arg1) throws ServletException, IOException 
	{
		System.out.println("first servlet class service methode is executed ");
	}

}

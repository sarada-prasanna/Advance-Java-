package com.org;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.Random;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

@WebServlet("/generate")
public class GenerateCaptch extends HttpServlet
{
	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException 
	{
		Random random = new Random();
		
		String generateCaptch = ""+random.nextInt(9)+random.nextInt(9)+random.nextInt(9)+random.nextInt(9);
		
		HttpSession session = req.getSession();
		session.setAttribute("generateCaptch", generateCaptch);
		
		PrintWriter out = resp.getWriter();
		resp.setContentType("text/html");
		
		out.println("<h1>Generate captch "+generateCaptch+"</h1>");
		
		out.println("<form action='usercaptch'>"
				+ "<input type='text' name='userCaptch'>"
				+ "<button type='submit' name='submit'>verify</button>"
				+ "</form>");
	}

}

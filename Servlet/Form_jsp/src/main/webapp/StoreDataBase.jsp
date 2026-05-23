<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ page import="java.sql.Connection" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
<% String name = request.getParameter("name");
   String age = request.getParameter("age");
   String email = request.getParameter("email");
   String password = request.getParameter("password");
   try{
   Class.forName("com.mysql.cj.jdbc.Driver");
   Conncetion con = DriverManager.getConnection("jdbc:mysql://localhost:3306/first_jdbc","root","root");
   }
   catch(Exception e)
   {
	   e.printStackTrace();
   }
   
%>
</body>
</html>
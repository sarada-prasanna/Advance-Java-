<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
	<%
	      String val = request.getParameter("number");
	      int num = Integer.parseInt(val);
	      
	      if(num%2==0)
	      {%>
	    	  <h1>The Number <%= num %> is an Even Number.</h1>
	      <%}
	      
	      else 
	      {%>
	    	  <h1>The Number <%= num %> is an Odd Number.</h1>
	     <%}
	%>
	<a href="Test.jsp">Back To Home</a>
</body>
</html>
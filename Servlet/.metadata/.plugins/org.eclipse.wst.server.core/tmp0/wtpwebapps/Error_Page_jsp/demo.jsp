<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8" errorPage="error.jsp"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>

	<%
	System.out.println(10 / 0);
	%>
	<%
	try {
		System.out.println(10 / 0);
	} catch (Exception e) {
		e.printStackTrace();
	}
	%>
	<h1>There is no error.</h1>
</body>
</html>
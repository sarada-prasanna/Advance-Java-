<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
<%!int a = 20;
   public String isEven(int a)
   {
	     if(a%2 == 0)
	     {
	    	 return  (a + " is even number");
	     }
	     else
	     {
	    	return (a + " is odd number");
	     }
   }
%>
<%! int b = 49;
 public String isEven2(int a)
 {
	 return a%2 == 0 ? (a + " is an even number ") : (a + "is an odd number");
 }%>
   <%! 
   int n = 100;
   public int A(int n)
   {
		   for(int i=1;i<n;i++)
		   {
			   try{
			   Thread.sleep(1000);
			   return i;
			   }
			   catch(Exception e)
			   {
				   e.printStackTrace();
			   }
		   }
	   return 0;
   }%>
  <p><%=isEven(a)%></p>
  <p><%=isEven2(b) %></p>
  <p><%=A(n) %></p>
</body>
</html>
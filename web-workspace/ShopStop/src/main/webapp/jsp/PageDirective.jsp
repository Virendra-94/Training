
<%@page language="java" contentType="text/html; charset=ISO-8859-1"
	pageEncoding="ISO-8859-1"
	info="Created by Virendra during JSP Training" buffer="16kb"
	errorPage="myerrorPage.jsp"%>
<%@page import="java.time.LocalDateTime, java.util.*"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Page Directive Demo</title>
</head>
<body>
	<H1>Page Directive Attributes Demo</H1>

	<p>
		Today is :
		<%=LocalDateTime.now()%>
		<!-- 100/0 -> Will Give Error-->
	<p><%=100 / 10%></p>

	<p><%=getServletInfo()%></p>
</body>
</html>
<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body
	style="background-color: #f0f0f0; color: #333; font-family: Arial, sans-serif; text-align: center;">
	<h1>Welcome to My Web Application</h1>
	<hr>
	<p>This is a simple JSP page with a light background and dark text.</p>
	<p>Feel free to customize this page as needed.</p>
	<p>
		Current Date and Time:
		<%=new java.util.Date()%>
	</p>
	<p>Enjoy Coding!</p>
</body>

<!--
HelloWorld is name of the servlet annotated with @WebServlet("/HelloWorld") 
-->

<a href="Hello " target="_blank">HelloWorld Servlet</a>
<br>
<br>
<a href="SecondServlet" target="_blank">Second Servlet</a>
<br>
<br>
<a href="ResponseMethodDemo" target="_blank">HTTPServlet Response Methods</a>

<footer style="margin-top: 20px; font-size: 0.8em; color: #666;">
	<p>&copy; 2023 My Web Application</p>
</footer>
</html>
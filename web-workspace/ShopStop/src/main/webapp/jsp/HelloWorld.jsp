<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body style="background-color: teal">
	<h1>Hello World from JSP</h1>
	<!-- Static Content -->
	<hr>

	<!-- Scriptlet used to generate Dynamic Content -->
	<%
	out.print("Hello from Java Scriptlet");
	out.print("Your IP Address is : " + request.getRemoteAddr());
	%>

	<!-- JSP Expression -->
	<p>
		<strong>Today's Data is : <%=new java.util.Date().toLocaleString()%></strong>
	</p>


	<jsp:include page="footer.jsp"></jsp:include><!-- include directive -->
</body>
</html>
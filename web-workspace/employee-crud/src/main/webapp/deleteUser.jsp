<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@page import="com.coforge.training.employeecrud.model.Employee"%>
<%@page import="com.coforge.training.employeecrud.dao.EmployeeDAO"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Delete Employees</title>
</head>
<body>
	<jsp:useBean id="u"
		class="com.coforge.training.employeecrud.model.Employee"></jsp:useBean>
	<jsp:setProperty property="*" name="u" />
	<%
	EmployeeDAO.deleteEmployee(u);
	response.sendRedirect("ViewServlet");
	%>
</body>
</html>
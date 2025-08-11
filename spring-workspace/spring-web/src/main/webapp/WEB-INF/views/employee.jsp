<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form"%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Employee Registration</title>
</head>
<body>
	<h2>Welcome, Enter the Employee Details</h2>

	<form:form action="addEmployee" method="post" modelAttribute="emp">
		<table>
			<tr>
			<!-- Path should be same as properties in Employee class -->
				<td><form:label path="name" />Employee Name</td> 
				<td><form:input path="name" /></td>
			</tr>

			<tr>
				<td><form:label path="id" />Employee Id</td>
				<td><form:input path="id" /></td>
			</tr>

			<tr>
				<td><form:label path="contactNumber" />Contact Number</td>
				<td><form:input path="contactNumber" /></td>
			</tr>

			<tr>
				<td><input type="submit" value="Submit"></td>
			</tr>
		</table>
	</form:form>
</body>
</html>
<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Embedding Java Code in JSP</title>

<!-- Java Declaration -->
<%!String[] names = { "Khaki", "Aqua", "GreenYellow", "Crimson", "OrangeRed", "Yellow", "Pink", "Brown" };%>
</head>
<body>

	<h1 style="text-align: center">List of Colors in JSP</h1>
	<table border="1" style="width: 50%; margin: auto; text-align: center;">
		<tr>
			<th>Name</th>
		</tr>
		<!-- Java Scriplet -->
		<%
		for (int i = 0; i < names.length; i++) {
		%>
		<tr>
			<td style="background-color:<%=names[i]%>" width="200"><%=names[i]%></td>
		</tr>
		<%
		}
		%>
	</table>
</body>

</html>




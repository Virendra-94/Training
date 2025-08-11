<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<html>
<head>
<title>Flight Management</title>
<link rel="stylesheet"
	href="https://stackpath.bootstrapcdn.com/bootstrap/4.3.1/css/bootstrap.min.css">
</head>
<body>

	<header>
		<nav class="navbar navbar-expand-md navbar-dark"
			style="background-color: #003049">
			<img alt="logo" src="https://images.vexels.com/media/users/3/228694/isolated/preview/d1a91e29a67a6077f6ba34e8779778e3-plane-taking-off-logo.png" width="60px">
			<div>
				<a href="<%=request.getContextPath()%>/list" class="navbar-brand">
					Flight Management App </a>
			</div>
		</nav>
	</header>
	<br>

	<div class="container col-md-10">
		<h3 class="text-center">List of Flights</h3>
		<hr>
		<div class="container text-left">
			<a href="<%=request.getContextPath()%>/new" class="btn"
				style="background-color: #780000; color: #ffffff">Add New Flight</a>
		</div>
		<br>
		<table class="table table-bordered">
			<thead>
				<tr>
					<th>Flight No</th>
					<th>Airline</th>
					<th>Departure City</th>
					<th>Arrival City</th>
					<th>Departure Time</th>
					<th>Actions</th>
				</tr>
			</thead>
			<tbody>
				<c:forEach var="flight" items="${listFlight}">
					<tr>
						<td><c:out value="${flight.flightNo}" /></td>
						<td><c:out value="${flight.airline}" /></td>
						<td><c:out value="${flight.departureCity}" /></td>
						<td><c:out value="${flight.arrivalCity}" /></td>
						<td><c:out value="${flight.departureTime}" /></td>
						<td><a href="edit?id=<c:out value='${flight.id}' />"
							class="btn btn-sm" style="background-color: #669bbc; color: #fff">Edit</a>
							&nbsp;&nbsp;&nbsp;&nbsp; <a
							href="delete?id=<c:out value='${flight.id}' />"
							class="btn btn-sm" style="background-color: #c1121f; color: #fff">Delete</a>
						</td>
					</tr>
				</c:forEach>
			</tbody>
		</table>
	</div>
</body>
</html>
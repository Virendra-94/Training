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
			<div>
				<a href="<%=request.getContextPath()%>/list" class="navbar-brand">
					Flight Management App </a>
			</div>
		</nav>
	</header>
	<br>
	<div class="container col-md-5">
		<div class="card">
			<div class="card-body">
				<c:if test="${flight != null}">
					<form action="update" method="post"></form>
				</c:if>
				<c:if test="${flight == null}">
					<form action="insert" method="post"></form>
				</c:if>

				<caption>
					<h2>
						<c:if test="${flight != null}"> Edit Flight </c:if>
						<c:if test="${flight == null}"> Add New Flight </c:if>
					</h2>
				</caption>

				<c:if test="${flight != null}">
					<input type="hidden" name="id"
						value="<c:out value='${flight.id}' />" />
				</c:if>

				<fieldset class="form-group">
					<label>Flight No</label> <input type="text"
						value="<c:out value='${flight.flightNo}' />" class="form-control"
						name="flightNo" required="required">
				</fieldset>

				<fieldset class="form-group">
					<label>Airline</label> <input type="text"
						value="<c:out value='${flight.airline}' />" class="form-control"
						name="airline" required="required">
				</fieldset>

				<fieldset class="form-group">
					<label>Departure City</label> <input type="text"
						value="<c:out value='${flight.departureCity}' />"
						class="form-control" name="departureCity">
				</fieldset>

				<fieldset class="form-group">
					<label>Arrival City</label> <input type="text"
						value="<c:out value='${flight.arrivalCity}' />"
						class="form-control" name="arrivalCity">
				</fieldset>

				<fieldset class="form-group">
					<label>Departure Time</label> <input type="datetime-local"
						value="<c:out value='${flight.departureTime}' />"
						class="form-control" name="departureTime" required="required">
				</fieldset>

				<button type="submit" class="btn"
					style="background-color: #fdf0d5; color: #000; border: 1px solid #000">Save</button>


			</div>
		</div>
	</div>
</body>
</html>
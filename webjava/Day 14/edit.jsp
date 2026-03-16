<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Update Employee Details Form</title>
</head>
<body>
	<c:set var="emp" value="${requestScope.emp_details}" />	
	<form  method="post">
		<table style="background-color: lightgrey; margin: auto">		
			<tr>
				<td>Email</td>
				<td><input type="email" name="email" value="${emp.email}"
					readonly="readonly" /></td>
			</tr>
			<tr>
				<td>First Name</td>
				<td><input type="text" name="firstName"
					value="${emp.firstName}" readonly="readonly" /></td>
			</tr>
			<tr>
				<td>Last Name</td>
				<td><input type="text" name="lastName" value="${emp.lastName}"
					readonly="readonly" /></td>
			</tr>
			<tr>
				<td>Password</td>
				<td><input type="password" name="password"
					value="${emp.password}" /></td>
			</tr>
			<tr>
				<td>Join Date</td>
				<td><input type="date" name="joinDate" value="${emp.joinDate}" /></td>
			</tr>
			<tr>
				<td>Employment Type</td>
				<td><input type="text" name="empType" value="${emp.empType}" /></td>
			</tr>
			<tr>
				<td><input type="submit" value="Update Employee Details" /></td>
			</tr>
		</table>
	</form>
</body>
</html>
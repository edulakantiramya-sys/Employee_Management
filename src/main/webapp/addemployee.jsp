<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
pageEncoding="ISO-8859-1"%>

<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>Add Employee</title>
<link rel="stylesheet" href="style.css">
</head>
<body>

<div class="container">
<h1>Add New Employee</h1>

<form action="<%=request.getContextPath()%>/addemployee" method="post">

<label>Name</label>
<input type="text" name="name" required>

<label>Age</label>
<input type="number" name="age" required>

<label>Email</label>
<input type="email" name="email" required>

<label>Salary</label>
<input type="number" step="0.01" name="salary" required>

<input type="submit" value="Add Employee">
</form>
</div>

</body>
</html>
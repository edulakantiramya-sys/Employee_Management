<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
pageEncoding="ISO-8859-1"%>

<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>Signup</title>
<link rel="stylesheet" href="style.css">
</head>
<body>

<div class="container">
<h1>Signup</h1>

<form action="signup" method="post">

<label>Username</label>
<input type="text" name="username" required>

<label>Password</label>
<input type="password" name="password" required>

<label>Confirm Password</label>
<input type="password" name="confirmpassword" required>

<input type="submit" value="Signup">

<p class="center">
Already a user?
<a href="index.html">Login</a>
</p>

</form>
</div>

</body>
</html>
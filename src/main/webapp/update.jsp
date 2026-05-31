<%@page import="com.employee"%>
<%@page import="com.EmployeeDao"%>

<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>Update Employee</title>
</head>
<body>

<%
int empid = Integer.parseInt(request.getParameter("id"));
EmployeeDao dao = new EmployeeDao();
employee emp = dao.getEmployee(empid);
%>

<div class="container">
<h1>Update Employee</h1>

<form action="update" method="post">

<input type="hidden" name="id" value="<%= emp.getEmpid() %>">

<label>Name</label>
<input type="text" name="name" value="<%= emp.getName() %>">

<label>Age</label>
<input type="number" name="age" value="<%= emp.getAge() %>">

<label>Email</label>
<input type="email" name="email" value="<%= emp.getEmail() %>">

<label>Salary</label>
<input type="number" step="0.01"
name="salary" value="<%= emp.getSalary() %>">

<input type="submit" value="Update Employee">

</form>
</div>

</body>
</html>
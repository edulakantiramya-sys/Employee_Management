<%@ page import="java.util.*,com.employee" %>
<%@ page language="java"
    contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Employee List</title>

<!-- Your existing CSS -->
<link rel="stylesheet" href="css/style.css">

</head>
<body>

<div class="employee-page">

    <h1>Employee Management System</h1>

    <a href="addemployee.jsp" class="add-employee">Add Employee</a>

    <%
        List<employee> emplist =
        (List<employee>) request.getAttribute("emplist");
    %>

    <table>
        <tr>
            <th>ID</th>
            <th>Name</th>
            <th>Age</th>
            <th>Email</th>
            <th>Salary</th>
            <th>Update</th>
            <th>Delete</th>
        </tr>

        <%
        if (emplist != null) {
            for (employee emp : emplist) {
        %>
        <tr>
            <td><%= emp.getEmpid() %></td>
            <td><%= emp.getName() %></td>
            <td><%= emp.getAge() %></td>
            <td><%= emp.getEmail() %></td>
            <td><%= emp.getSalary() %></td>

            <td>
                <a href="update.jsp?id=<%= emp.getEmpid() %>"
                   class="emp-update">Update</a>
            </td>

            <td>
                <a href="delete?id=<%= emp.getEmpid() %>"
                   class="emp-delete">Delete</a>
            </td>
        </tr>
        <%
            }
        }
        %>
    </table>

</div>

</body>
</html>
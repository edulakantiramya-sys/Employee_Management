package com.servlet;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

import com.EmployeeDao;
import com.employee;

@WebServlet("/update")
public class updateservlet extends HttpServlet {

    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        int empid =
                Integer.parseInt(request.getParameter("id"));

        String name =
                request.getParameter("name");

        int age =
                Integer.parseInt(request.getParameter("age"));

        String email =
                request.getParameter("email");

        double salary =
                Double.parseDouble(
                        request.getParameter("salary"));

        employee emp = new employee();
        emp.setEmpid(empid);
        emp.setName(name);
        emp.setAge(age);
        emp.setEmail(email);
        emp.setSalary(salary);

        EmployeeDao dao = new EmployeeDao();

        dao.updateEmployee(emp);

        response.sendRedirect("employee");
    }
}
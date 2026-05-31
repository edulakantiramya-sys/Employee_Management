package com.servlet;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

import com.EmployeeDao;
import com.employee;

@WebServlet("/addemployee")
public class addemployee extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        String name =
                request.getParameter("name");

        int age =
                Integer.parseInt(
                        request.getParameter("age"));

        String email =
                request.getParameter("email");

        double salary =
                Double.parseDouble(
                        request.getParameter("salary"));

        employee emp =
                new employee(name,
                             age,
                             email,
                             salary);

        EmployeeDao dao =
                new EmployeeDao();

        dao.addemployee(emp);

        response.sendRedirect("employee");
    }
}
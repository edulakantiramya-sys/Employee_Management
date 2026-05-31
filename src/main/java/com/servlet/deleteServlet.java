package com.servlet;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

import com.EmployeeDao;

@WebServlet("/delete")
public class deleteServlet extends HttpServlet
{
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException 
	{
		int empId=Integer.parseInt(request.getParameter("id"));
		EmployeeDao employeedao=new EmployeeDao();
		employeedao.deleteEmployee(empId);
		response.sendRedirect("employee");
	}

}

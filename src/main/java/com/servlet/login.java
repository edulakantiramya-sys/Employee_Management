package com.servlet;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;

import com.DataAccessObjectLayer;
import com.User;

@WebServlet("/login")
public class login extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        response.sendRedirect("index.html");
    }

    @Override
    protected void doPost(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {
          
        String username = request.getParameter("username");
        String password = request.getParameter("password");

        User user = new User(username,password);

        DataAccessObjectLayer DAO =
                new DataAccessObjectLayer();

        boolean isValid =
                DAO.validateUser(user);

        if(isValid)
        {
        	HttpSession session=request.getSession();
        	String name=user.getUsername().split("@")[0];
        	session.setAttribute("username", name);
            RequestDispatcher requestdispatcher =
                    request.getRequestDispatcher("employee");

            requestdispatcher.forward(request,response);
        }
        else
        {
            RequestDispatcher requestdispatcher =
                    request.getRequestDispatcher("index.html");

            requestdispatcher.forward(request,response);
        }
    }
}
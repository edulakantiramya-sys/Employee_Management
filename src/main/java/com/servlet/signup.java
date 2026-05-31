package com.servlet;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

import com.DataAccessObjectLayer;
import com.User;

@WebServlet("/signup")
public class signup extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        response.sendRedirect("signup.jsp");
    }

    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        String username =
                request.getParameter("username");

        String password =
                request.getParameter("password");

        String confirmpassword =
                request.getParameter("confirmpassword");

        if(password.equals(confirmpassword))
        {
            User user = new User(username,password);

            DataAccessObjectLayer DAO =
                    new DataAccessObjectLayer();

            try {

                DAO.saveUser(user);

                RequestDispatcher requestdispatcher =
                        request.getRequestDispatcher("index.html");

                requestdispatcher.forward(request,response);

            } catch(Exception e)
            {
                e.printStackTrace();
            }
        }
        else
        {
            response.getWriter()
                    .println("Password mismatch");
        }
    }
}
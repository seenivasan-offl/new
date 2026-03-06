package com.medical.controller;

import java.io.IOException;
import javax.servlet.*;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

import com.medical.command.LoginCommand;

@WebServlet("/login")
public class LoginServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
                          throws ServletException, IOException {

        LoginCommand command = new LoginCommand();

        boolean status = command.execute(request);

        if(status) {

            HttpSession session = request.getSession();
            session.setAttribute("userId",
            request.getParameter("userId"));

            response.sendRedirect("home.jsp");

        } else {

            RequestDispatcher rd =
            request.getRequestDispatcher("login.jsp");

            rd.forward(request,response);

        }
    }
}
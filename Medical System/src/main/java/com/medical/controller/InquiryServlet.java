package com.medical.controller;

import java.io.IOException;
import javax.servlet.*;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

import com.medical.command.InquiryCommand;

@WebServlet("/inquiry")
public class InquiryServlet extends HttpServlet {

 protected void doGet(HttpServletRequest request,
                      HttpServletResponse response)
                      throws ServletException, IOException {

    InquiryCommand command =
    new InquiryCommand();

    command.execute(request);

    RequestDispatcher rd =
    request.getRequestDispatcher("inquiry.jsp");

    rd.forward(request, response);
 }
}
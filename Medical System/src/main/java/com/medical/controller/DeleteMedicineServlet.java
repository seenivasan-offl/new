package com.medical.controller;

import java.io.IOException;

import javax.servlet.*;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

import com.medical.command.DeleteMedicineCommand;

@WebServlet("/deleteMedicine")
public class DeleteMedicineServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
                          throws ServletException, IOException {

        DeleteMedicineCommand command =
        new DeleteMedicineCommand();

        command.execute(request);

        response.sendRedirect("home.jsp");
    }
}
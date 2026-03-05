package com.medical.controller;

import java.io.IOException;

import javax.servlet.*;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

import com.medical.command.AddMedicineCommand;

@WebServlet("/addMedicine")
public class AddMedicineServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
                          throws ServletException, IOException {

        AddMedicineCommand command = new AddMedicineCommand();

        command.execute(request);

        response.sendRedirect("home.jsp");
    }
}
package com.medical.controller;

import java.io.IOException;

import javax.servlet.*;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

import com.medical.command.ModifyMedicineCommand;

@WebServlet("/modifyMedicine")
public class ModifyMedicineServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
                          throws ServletException, IOException {

        ModifyMedicineCommand command =
        new ModifyMedicineCommand();

        command.execute(request);

        RequestDispatcher rd =
        request.getRequestDispatcher("modifyMedicine.jsp");

        rd.forward(request, response);
    }
}
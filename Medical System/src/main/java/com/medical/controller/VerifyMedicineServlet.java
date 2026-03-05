package com.medical.controller;

import java.io.IOException;

import javax.servlet.*;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

import com.medical.command.VerifyMedicineCommand;

@WebServlet("/verifyMedicine")
public class VerifyMedicineServlet extends HttpServlet {

 protected void doPost(HttpServletRequest request,
                       HttpServletResponse response)
                       throws ServletException, IOException {

    VerifyMedicineCommand command =
    new VerifyMedicineCommand();

    boolean result = command.execute(request);

    if(result){

        response.sendRedirect("home.jsp");

    }else{

        RequestDispatcher rd =
        request.getRequestDispatcher("verifyMedicine.jsp");

        rd.forward(request, response);
    }
 }
}
}
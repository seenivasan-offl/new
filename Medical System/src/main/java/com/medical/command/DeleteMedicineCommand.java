package com.medical.command;

import java.io.IOException;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.medical.dao.MedicineDAO;

public class DeleteMedicineCommand {

    public void execute(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        int medId = Integer.parseInt(request.getParameter("medId"));

        MedicineDAO dao = new MedicineDAO();

        String status = dao.getMedicineStatus(medId);

        if (status == null) {

            request.setAttribute("error", "Medicine ID not available");

        } else if ("D".equals(status)) {

            request.setAttribute("error", "Medicine already deleted");

        } else {

            boolean deleted = dao.deleteMedicine(medId);

            if (deleted) {
                request.setAttribute("message", "Medicine deleted successfully");
            } else {
                request.setAttribute("error", "Delete operation failed");
            }
        }

        RequestDispatcher rd = request.getRequestDispatcher("deleteMedicine.jsp");
        rd.forward(request, response);
    }
}
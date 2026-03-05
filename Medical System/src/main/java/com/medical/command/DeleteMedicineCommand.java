package com.medical.command;

import javax.servlet.http.HttpServletRequest;

import com.medical.dao.MedicineDAO;

public class DeleteMedicineCommand {

    public void execute(HttpServletRequest request) {

        int medId =
        Integer.parseInt(request.getParameter("medId"));

        MedicineDAO dao = new MedicineDAO();

        dao.deleteMedicine(medId);
    }
}
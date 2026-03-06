package com.medical.command;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;

import com.medical.dao.MedicineDAO;

public class VerifyMedicineCommand {

    public boolean execute(HttpServletRequest request) {

        HttpSession session = request.getSession();

        String loginUser =
        (String) session.getAttribute("userId");

        int medId =
        Integer.parseInt(request.getParameter("medId"));

        MedicineDAO dao = new MedicineDAO();

        String createdBy = dao.getCreatedBy(medId);
        
        if(createdBy == null){

            request.setAttribute("errorMsg",
            "Medicine ID not available.");

            return false;
        }

        if(loginUser.equals(createdBy)){

            request.setAttribute("errorMsg",
            "You cannot verify your own record.");

            return false;

        }else{

            dao.verifyMedicine(medId, loginUser);

            request.setAttribute("successMsg",
            "Medicine verified successfully.");

            return true;

        }
    }
}
package com.medical.command;

import java.util.List;
import javax.servlet.http.HttpServletRequest;

import com.medical.dao.MedicineDAO;
import com.medical.dto.MedicineDTO;

public class InquiryCommand {

    public void execute(HttpServletRequest request){

        MedicineDAO dao = new MedicineDAO();

        List<MedicineDTO> list =
        dao.getAllMedicines();

        request.setAttribute("medicineList", list);
    }
}
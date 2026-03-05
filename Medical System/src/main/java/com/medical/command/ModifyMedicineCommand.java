package com.medical.command;

import javax.servlet.http.HttpServletRequest;

import com.medical.dao.MedicineDAO;
import com.medical.dto.MedicineDTO;

public class ModifyMedicineCommand {

    public void execute(HttpServletRequest request) {

        MedicineDTO dto = new MedicineDTO();

        dto.setMedId(Integer.parseInt(request.getParameter("medId")));
        dto.setMedName(request.getParameter("medName"));
        dto.setMedType(request.getParameter("medType"));
        dto.setDosage(request.getParameter("dosage"));
        dto.setPrice(Double.parseDouble(request.getParameter("price")));
        dto.setQuantity(Integer.parseInt(request.getParameter("quantity")));
        dto.setManufacturer(request.getParameter("manufacturer"));
        dto.setExpiryDate(request.getParameter("expiryDate"));
        dto.setDescription(request.getParameter("description"));

        MedicineDAO dao = new MedicineDAO();

        dao.modifyMedicine(dto);
    }
}
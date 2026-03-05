package com.medical.command;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;

import com.medical.dao.MedicineDAO;
import com.medical.dto.MedicineDTO;

public class AddMedicineCommand {

    public void execute(HttpServletRequest request) {

        HttpSession session = request.getSession();

        String user = (String) session.getAttribute("userId");

        MedicineDTO dto = new MedicineDTO();

        dto.setMedName(request.getParameter("medName"));
        dto.setMedType(request.getParameter("medType"));
        dto.setDosage(request.getParameter("dosage"));
        dto.setPrice(Double.parseDouble(request.getParameter("price")));
        dto.setQuantity(Integer.parseInt(request.getParameter("quantity")));
        dto.setManufacturer(request.getParameter("manufacturer"));
        dto.setExpiryDate(request.getParameter("expiryDate"));
        dto.setDescription(request.getParameter("description"));
        dto.setCreatedBy(user);

        MedicineDAO dao = new MedicineDAO();

        dao.addMedicine(dto);
    }
}
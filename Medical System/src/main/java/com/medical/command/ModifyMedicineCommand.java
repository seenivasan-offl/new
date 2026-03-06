package com.medical.command;

import javax.servlet.http.HttpServletRequest;

import com.medical.dao.MedicineDAO;
import com.medical.dto.MedicineDTO;

public class ModifyMedicineCommand {

	public boolean execute(HttpServletRequest request) {

	    String medIdStr = request.getParameter("medId");

	    if(medIdStr == null || medIdStr.trim().isEmpty()){
	        request.setAttribute("errorMsg","Please enter Medicine ID.");
	        return false;
	    }

	    int medId = Integer.parseInt(medIdStr);

	    MedicineDAO dao = new MedicineDAO();

	    boolean exists = dao.checkMedicineExists(medId);

	    if(!exists){

	        request.setAttribute("errorMsg",
	        "Medicine ID not available.");

	        return false;
	    }

	    MedicineDTO dto = new MedicineDTO();

	    dto.setMedId(medId);
	    dto.setMedName(request.getParameter("medName"));
	    dto.setMedType(request.getParameter("medType"));
	    dto.setDosage(request.getParameter("dosage"));
	    dto.setPrice(Double.parseDouble(request.getParameter("price")));
	    dto.setQuantity(Integer.parseInt(request.getParameter("quantity")));
	    dto.setManufacturer(request.getParameter("manufacturer"));
	    dto.setExpiryDate(request.getParameter("expiryDate"));
	    dto.setDescription(request.getParameter("description"));

	    dao.modifyMedicine(dto);

	    request.setAttribute("successMsg",
	    "Medicine modified successfully.");

	    return true;
	}
}
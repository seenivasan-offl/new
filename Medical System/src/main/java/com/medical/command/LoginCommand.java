package com.medical.command;

import javax.servlet.http.HttpServletRequest;
import com.medical.dto.*;
import com.medical.dao.*;

public class LoginCommand {
	public boolean execute(HttpServletRequest request) {
		UserDTO dto=new UserDTO();
		dto.setUserId(request.getParameter("userId"));
		dto.setPassword(request.getParameter("password"));
		UserDAO dao =new UserDAO();
		return dao.validateUser(dto);
	}
}

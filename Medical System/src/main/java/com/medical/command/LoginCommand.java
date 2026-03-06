package com.medical.command;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;

import com.medical.dto.*;
import com.medical.dao.*;

public class LoginCommand {
	public boolean execute(HttpServletRequest request) {
		UserDTO dto=new UserDTO();
		dto.setUserId(request.getParameter("userId"));
		dto.setPassword(request.getParameter("password"));
		UserDAO dao =new UserDAO();
		boolean valid = dao.validateUser(dto);

        if(!valid){

            request.setAttribute("errorMsg",
            "User not available");

            return false;

        }else{

            HttpSession session = request.getSession();

            session.setAttribute("userId",
            dto.getUserId());

            return true;
        }
    }
}

package com.medical.dao;

import java.sql.*;

import com.medical.dto.UserDTO;
import com.medical.query.IQuery;
import com.medical.util.DBConnection;

public class UserDAO {

    public boolean validateUser(UserDTO dto) {

        boolean status = false;

        try {

            Connection con = DBConnection.getConnection();

            PreparedStatement ps =
            con.prepareStatement(IQuery.LOGIN_QUERY);

            ps.setString(1, dto.getUserId());
            ps.setString(2, dto.getPassword());

            ResultSet rs = ps.executeQuery();

            if(rs.next()) {
                status = true;
            }

        } catch(Exception e) {
            e.printStackTrace();
        }

        return status;
    }
}
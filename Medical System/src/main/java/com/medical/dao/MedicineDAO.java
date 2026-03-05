package com.medical.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import com.medical.dto.MedicineDTO;
import com.medical.query.IQuery;
import com.medical.util.DBConnection;

public class MedicineDAO {

    public void addMedicine(MedicineDTO dto) {

        try {

            Connection con = DBConnection.getConnection();

            PreparedStatement ps =
            con.prepareStatement(IQuery.ADD_MEDICINE);

            ps.setString(1, dto.getMedName());
            ps.setString(2, dto.getMedType());
            ps.setString(3, dto.getDosage());
            ps.setDouble(4, dto.getPrice());
            ps.setInt(5, dto.getQuantity());
            ps.setString(6, dto.getManufacturer());
            ps.setString(7, dto.getExpiryDate());
            ps.setString(8, dto.getDescription());
            ps.setString(9, dto.getCreatedBy());

            ps.executeUpdate();

        } catch(Exception e){
            e.printStackTrace();
        }
    }
    
    public void modifyMedicine(MedicineDTO dto) {

        try {

            Connection con = DBConnection.getConnection();

            PreparedStatement ps =
            con.prepareStatement(IQuery.MODIFY_MEDICINE);

            ps.setString(1, dto.getMedName());
            ps.setString(2, dto.getMedType());
            ps.setString(3, dto.getDosage());
            ps.setDouble(4, dto.getPrice());
            ps.setInt(5, dto.getQuantity());
            ps.setString(6, dto.getManufacturer());
            ps.setString(7, dto.getExpiryDate());
            ps.setString(8, dto.getDescription());
            ps.setInt(9, dto.getMedId());

            ps.executeUpdate();

        } catch(Exception e){
            e.printStackTrace();
        }
    }
    
    public void deleteMedicine(int medId) {

        try {

            Connection con = DBConnection.getConnection();

            PreparedStatement ps =
            con.prepareStatement(IQuery.DELETE_MEDICINE);

            ps.setInt(1, medId);

            ps.executeUpdate();

        } catch(Exception e){
            e.printStackTrace();
        }
    }
    public void verifyMedicine(int medId, String user) {

        try {

            Connection con = DBConnection.getConnection();

            PreparedStatement ps =
            con.prepareStatement(IQuery.VERIFY_MEDICINE);

            ps.setString(1, user);
            ps.setInt(2, medId);

            ps.executeUpdate();

        } catch(Exception e){
            e.printStackTrace();
        }
    }
    public String getCreatedBy(int medId){

        String createdBy = null;

        try{

            Connection con = DBConnection.getConnection();

            PreparedStatement ps =
            con.prepareStatement("SELECT CREATED_BY FROM MEDICINE_MASTER WHERE MED_ID=?");

            ps.setInt(1, medId);

            ResultSet rs = ps.executeQuery();

            if(rs.next()){
                createdBy = rs.getString("CREATED_BY");
            }

        }catch(Exception e){
            e.printStackTrace();
        }

        return createdBy;
    }
}
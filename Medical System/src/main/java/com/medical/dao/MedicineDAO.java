package com.medical.dao;
import java.util.ArrayList;
import java.util.List;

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
    
    
    public boolean deleteMedicine(int medId) {

        boolean result = false;

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps =
             con.prepareStatement(IQuery.DELETE_MEDICINE)) {

            ps.setInt(1, medId);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                result = true;
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return result;
    }
    
    public String getMedicineStatus(int medId) {

        String status = null;

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps =
             con.prepareStatement("SELECT STATUS FROM MEDICINE_MASTER WHERE MED_ID=?")) {

            ps.setInt(1, medId);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                status = rs.getString("STATUS");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return status;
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
    
    public List<MedicineDTO> getAllMedicines(){

        List<MedicineDTO> list = new ArrayList<>();

        try{

            Connection con = DBConnection.getConnection();

            PreparedStatement ps =
            con.prepareStatement(IQuery.GET_ALL_MEDICINES);

            ResultSet rs = ps.executeQuery();

            while(rs.next()){

                MedicineDTO dto = new MedicineDTO();

                dto.setMedId(rs.getInt("MED_ID"));
                dto.setMedName(rs.getString("MED_NAME"));
                dto.setMedType(rs.getString("MED_TYPE"));
                dto.setDosage(rs.getString("DOSAGE"));
                dto.setPrice(rs.getDouble("PRICE"));
                dto.setQuantity(rs.getInt("QUANTITY"));
                dto.setManufacturer(rs.getString("MANUFACTURER"));
                dto.setExpiryDate(rs.getString("EXPIRY_DATE"));
                dto.setDescription(rs.getString("DESCRIPTION"));
                dto.setCreatedBy(rs.getString("CREATED_BY"));
                dto.setStatus(rs.getString("STATUS"));

                list.add(dto);
            }

            

        }catch(Exception e){
            e.printStackTrace();
        }

        return list;
    }
    public boolean checkMedicineExists(int medId){

        boolean exists = false;

        try{

            Connection con = DBConnection.getConnection();

            String sql =
            "select med_id from medicine_master where med_id=?";

            PreparedStatement ps =
            con.prepareStatement(sql);

            ps.setInt(1, medId);

            ResultSet rs = ps.executeQuery();

            if(rs.next()){
                exists = true;
            }

        }catch(Exception e){
            e.printStackTrace();
        }

        return exists;
    }
    
}
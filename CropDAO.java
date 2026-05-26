package com.farmerconnect.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import com.farmerconnect.model.Crop;
import com.farmerconnect.util.DBConnection;

public class CropDAO {

    // INSERT CROP
    public void insertCrop(Crop crop) {

        try {
            Connection con = DBConnection.getConnection();
            String sql = "INSERT INTO crops (crop_name, price, quantity, farmer_id) VALUES (?, ?, ?, ?)";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, crop.getCropName());
            ps.setDouble(2, crop.getPrice());
            ps.setInt(3, crop.getQuantity());
            ps.setInt(4, crop.getFarmerId());

            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }


    // GET ALL CROPS (USED BY BUYER)
    public List<Crop> getAllCrops() {

        List<Crop> list = new ArrayList<>();

        try {
            Connection con = DBConnection.getConnection();
            String sql = "SELECT * FROM crops";

            PreparedStatement ps = con.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                Crop crop = new Crop();
                crop.setId(rs.getInt("id"));
                crop.setCropName(rs.getString("crop_name"));
                crop.setPrice(rs.getDouble("price"));
                crop.setQuantity(rs.getInt("quantity"));
                crop.setFarmerId(rs.getInt("farmer_id"));
                list.add(crop);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }


    // GET CROPS ONLY BY FARMER (USED IN MyPosts)
    public List<Crop> getCropsByFarmerId(int farmerId) {

        List<Crop> list = new ArrayList<>();

        try {
            Connection con = DBConnection.getConnection();
            String sql = "SELECT * FROM crops WHERE farmer_id = ?";

            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, farmerId);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                Crop crop = new Crop();
                crop.setId(rs.getInt("id"));
                crop.setCropName(rs.getString("crop_name"));
                crop.setPrice(rs.getDouble("price"));
                crop.setQuantity(rs.getInt("quantity"));
                crop.setFarmerId(rs.getInt("farmer_id"));

                list.add(crop);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }


    // GET ONE CROP BY ID (USED IN NOTIFICATIONS)
    public Crop getCropById(int cropId) {

        Crop crop = null;

        try {
            Connection con = DBConnection.getConnection();
            String sql = "SELECT * FROM crops WHERE id = ?";

            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, cropId);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                crop = new Crop();
                crop.setId(rs.getInt("id"));
                crop.setCropName(rs.getString("crop_name"));
                crop.setPrice(rs.getDouble("price"));
                crop.setQuantity(rs.getInt("quantity"));
                crop.setFarmerId(rs.getInt("farmer_id"));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return crop;
    }
}

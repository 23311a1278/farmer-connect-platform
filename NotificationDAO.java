package com.farmerconnect.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import com.farmerconnect.model.Notification;
import com.farmerconnect.util.DBConnection;

public class NotificationDAO {

	public void addNotification(Notification n) {
	    try {
	        Connection con = DBConnection.getConnection();

	        String sql = "INSERT INTO notifications(farmer_id, buyer_id, crop_id, quantity, message) VALUES (?,?,?,?,?)";

	        PreparedStatement ps = con.prepareStatement(sql);
	        ps.setInt(1, n.getFarmerId());
	        ps.setInt(2, n.getBuyerId());
	        ps.setInt(3, n.getCropId());
	        ps.setInt(4, n.getQuantity());
	        ps.setString(5, n.getMessage());

	        ps.executeUpdate();

	    } catch (Exception e) {
	        e.printStackTrace();
	    }
	}


    public List<Notification> getNotificationsByFarmer(int farmerId) {
        List<Notification> list = new ArrayList<>();

        try {
            Connection con = DBConnection.getConnection();
            String sql = "SELECT * FROM notifications WHERE farmer_id=? ORDER BY created_at DESC";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, farmerId);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                Notification n = new Notification();
                n.setId(rs.getInt("id"));
                n.setFarmerId(rs.getInt("farmer_id"));
                n.setBuyerId(rs.getInt("buyer_id"));
                n.setCropId(rs.getInt("crop_id"));  // FIXED
                n.setMessage(rs.getString("message"));
                n.setCreatedAt(rs.getTimestamp("created_at"));
                list.add(n);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }
}

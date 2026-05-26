package com.farmerconnect.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import com.farmerconnect.model.Order;
import com.farmerconnect.util.DBConnection;

public class OrderDAO {

    // ---------------- INSERT ORDER ---------------- //
    public void insertOrder(Order order) {
        String sql = "INSERT INTO orders (crop_id, buyer_id, farmer_id, quantity) VALUES (?, ?, ?, ?)";

        try {
            Connection conn = DBConnection.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setInt(1, order.getCropId());
            ps.setInt(2, order.getBuyerId());
            ps.setInt(3, order.getFarmerId());
            ps.setInt(4, order.getQuantity());

            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // --------- FETCH ALL ORDERS FOR FARMER (FOR NOTIFICATIONS) -------- //
    public List<Order> getOrdersForFarmer(int farmerId) {
        List<Order> list = new ArrayList<>();

        try {
            Connection con = DBConnection.getConnection();

            String sql =
                "SELECT o.*, c.crop_name, u.name AS buyer_name " +
                "FROM orders o " +
                "JOIN crops c ON o.crop_id = c.id " +
                "JOIN users u ON o.buyer_id = u.id " +
                "WHERE o.farmer_id = ? " +
                "ORDER BY o.id DESC";

            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, farmerId);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                Order o = new Order();
                o.setId(rs.getInt("id"));
                o.setCropId(rs.getInt("crop_id"));
                o.setBuyerId(rs.getInt("buyer_id"));
                o.setFarmerId(rs.getInt("farmer_id"));
                o.setQuantity(rs.getInt("quantity"));

                // Extra fields from JOIN
                o.setBuyerName(rs.getString("buyer_name"));
                o.setCropName(rs.getString("crop_name"));

                list.add(o);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }
}

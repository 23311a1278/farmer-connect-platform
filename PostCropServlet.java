package com.farmerconnect.servlet;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.farmerconnect.dao.CropDAO;
import com.farmerconnect.model.Crop;
import com.farmerconnect.model.User;

@WebServlet("/postCrop")
public class PostCropServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        User user = (User) request.getSession().getAttribute("user");

        if (user == null) {
            response.sendRedirect("login.jsp");
            return;
        }

        String name = request.getParameter("cropName");
        String priceStr = request.getParameter("price");
        String qtyStr = request.getParameter("quantity");

        double price = Double.parseDouble(priceStr);
        int qty = Integer.parseInt(qtyStr);

        Crop crop = new Crop();
        crop.setCropName(name);
        crop.setPrice(price);
        crop.setQuantity(qty);
        crop.setFarmerId(user.getId());

        CropDAO dao = new CropDAO();
        dao.insertCrop(crop);

        response.sendRedirect("my-posts.jsp");
    }
}

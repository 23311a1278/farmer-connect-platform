package com.farmerconnect.servlet;

import java.io.IOException;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.farmerconnect.dao.CropDAO;
import com.farmerconnect.model.Crop;

@WebServlet("/viewCrops")
public class BuyerViewCropsServlet extends HttpServlet {

    @Override
	protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        CropDAO dao = new CropDAO();
        List<Crop> crops = dao.getAllCrops();

        request.setAttribute("crops", crops);

        // READ success=1 from redirect
        String success = request.getParameter("success");
        request.setAttribute("success", success);

        request.getRequestDispatcher("buyer-view-crops.jsp").forward(request, response);
    }
}

package com.restman.controller;

import com.restman.dao.DishDAO;
import com.restman.model.Dish;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet(name = "DishDetailPageServlet", urlPatterns = {"/dish-detail"})
public class DishDetailServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String idParam = req.getParameter("id");
        if (idParam == null) {
            resp.sendError(HttpServletResponse.SC_BAD_REQUEST, "Missing dish id");
            return;
        }
        int id;
        try {
            id = Integer.parseInt(idParam);
        } catch (NumberFormatException e) {
            resp.sendError(HttpServletResponse.SC_BAD_REQUEST, "Invalid dish id");
            return;
        }
        DishDAO dishDAO = new DishDAO();
        Dish dish = dishDAO.getById(id);
        if (dish == null) {
            resp.sendError(HttpServletResponse.SC_NOT_FOUND, "Dish not found");
            return;
        }
        req.setAttribute("dish", dish);
        req.getRequestDispatcher("/WEB-INF/views/customer/dishDetailPage.jsp").forward(req, resp);
    }
}


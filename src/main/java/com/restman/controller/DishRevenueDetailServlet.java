package com.restman.controller;

import com.restman.dao.DishRevenueDetailDAO;
import com.restman.model.DishRevenueDetail;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.time.LocalDate;
import java.time.ZoneId;
import java.util.Date;
import java.util.List;

@WebServlet("/report/dish/detail")
public class DishRevenueDetailServlet extends HttpServlet {
    private final DishRevenueDetailDAO dishRevenueDetailDAO = new DishRevenueDetailDAO();

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException {
        try {
            int dishId = Integer.parseInt(request.getParameter("dishId"));
            String startDateStr = request.getParameter("startDate");
            String endDateStr = request.getParameter("endDate");
            LocalDate startLocalDate = LocalDate.parse(startDateStr);
            LocalDate endLocalDate = LocalDate.parse(endDateStr);
            Date startDate = Date.from(startLocalDate.atStartOfDay(ZoneId.systemDefault()).toInstant());
            Date endDate = Date.from(endLocalDate.atStartOfDay(ZoneId.systemDefault()).toInstant());

            List<DishRevenueDetail> details = dishRevenueDetailDAO.getByDishIdAndDateRange(dishId, startDate, endDate);
            request.setAttribute("details", details);
            request.setAttribute("startDate", startDateStr);
            request.setAttribute("endDate", endDateStr);
            request.getRequestDispatcher("/WEB-INF/views/manager/dishRevenueDetailPage.jsp").forward(request, response);
        } catch (Exception e) {
            throw new ServletException(e);
        }
    }
}

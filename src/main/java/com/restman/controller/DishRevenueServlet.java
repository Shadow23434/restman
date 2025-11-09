package com.restman.controller;

import com.restman.dao.DishDAO;
import com.restman.dao.DishRevenueDAO;
import com.restman.model.DishRevenue;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

@WebServlet("/report/dish")
public class DishRevenueServlet extends HttpServlet {
    private DishRevenueDAO dishRevenueDAO = new DishRevenueDAO();
    private static final SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        try {
            String start = request.getParameter("startDate");
            String end = request.getParameter("endDate");
            DateTimeFormatter inputFmt = DateTimeFormatter.ofPattern("dd/MM/yyyy");
            DateTimeFormatter dbFmt = DateTimeFormatter.ofPattern("yyyy-MM-dd");
            if (start != null && start.matches("\\d{2}/\\d{2}/\\d{4}")) {
                LocalDate d = LocalDate.parse(start, inputFmt);
                start = d.format(dbFmt);
            }
            if (end != null && end.matches("\\d{2}/\\d{2}/\\d{4}")) {
                LocalDate d = LocalDate.parse(end, inputFmt);
                end = d.format(dbFmt);
            }
            String pageParam = request.getParameter("page");
            int page = 1;
            if (pageParam != null) {
                try {
                    page = Integer.parseInt(pageParam);
                    if (page < 1) page = 1;
                } catch (NumberFormatException ignored) {}
            }
            final int limit = 10;
            int totalCount = 0;
            int totalPages = 1;
            List<DishRevenue> revenues = null;
            Date startDate = null;
            Date endDate = null;
            if (start != null && end != null && !start.isEmpty() && !end.isEmpty()) {
                startDate = sdf.parse(start);
                endDate = sdf.parse(end);
                totalCount = dishRevenueDAO.getRevenueCount(startDate, endDate);
                totalPages = (int) Math.ceil((double) totalCount / limit);
                if (page > totalPages && totalPages > 0) page = totalPages;
                int offset = (page - 1) * limit;
                revenues = dishRevenueDAO.getRevenue(startDate, endDate, offset, limit);
            }
            request.setAttribute("revenues", revenues);
            request.setAttribute("startDate", start);
            request.setAttribute("endDate", end);
            request.setAttribute("currentPage", page);
            request.setAttribute("totalPages", totalPages);
            request.setAttribute("totalCount", totalCount);
        } catch (Exception e) {
            throw new ServletException(e);
        }
        request.getRequestDispatcher("/WEB-INF/views/manager/dishRevenuePage.jsp").forward(request, response);
    }
}
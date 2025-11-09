package com.restman.controller;

import com.restman.dao.InvoiceDAO;
import com.restman.model.Invoice;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/report/invoice")
public class InvoiceServlet extends HttpServlet {
    private final InvoiceDAO invoiceDAO = new InvoiceDAO();

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException {
        try {
            int orderId = Integer.parseInt(request.getParameter("orderId"));
            Invoice invoice = invoiceDAO.getByOrderId(orderId);
            request.setAttribute("invoice", invoice);
            request.getRequestDispatcher("/WEB-INF/views/manager/invoicePage.jsp").forward(request, response);
        } catch (Exception e) {
            throw new ServletException(e);
        }
    }
}

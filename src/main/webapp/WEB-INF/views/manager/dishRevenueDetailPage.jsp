<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="java.util.List, com.restman.model.DishRevenueDetail, java.text.SimpleDateFormat" %>
<%@ page import="com.restman.model.DishRevenueDetail" %>
<%
    List<DishRevenueDetail> details = (List<DishRevenueDetail>) request.getAttribute("details");
    SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
%>
<!DOCTYPE html>
<html>
<head>
    <title>Chi tiết doanh thu món ăn</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/static/css/base.css">
    <link rel="stylesheet" href="${pageContext.request.contextPath}/static/css/manager/dishRevenueDetail.css">
</head>
<body>
<div class="container">
    <button type="button" onclick="history.back()" class="btn btn-back" style="margin-bottom:16px;">
        <i class="fa fa-arrow-left"></i> Quay lại
    </button>
    <h2>Chi tiết doanh thu món ăn</h2>
    <div style="margin-bottom: 18px; color: #666;">
        <%
            String startDateStr = (String) request.getAttribute("startDate");
            String endDateStr = (String) request.getAttribute("endDate");
            String dishName = (details != null && !details.isEmpty() && details.getFirst().getDish() != null) ? details.getFirst().getDish().getName() : "ăn";

            if (startDateStr != null && !startDateStr.isEmpty() && endDateStr != null && !endDateStr.isEmpty()) {
                java.time.format.DateTimeFormatter inputFmt = java.time.format.DateTimeFormatter.ofPattern("yyyy-MM-dd");
                java.time.format.DateTimeFormatter outputFmt = java.time.format.DateTimeFormatter.ofPattern("dd/MM/yyyy");
                try {
                    startDateStr = java.time.LocalDate.parse(startDateStr, inputFmt).format(outputFmt);
                    endDateStr = java.time.LocalDate.parse(endDateStr, inputFmt).format(outputFmt);
                } catch (Exception ignore) {}
            }
        %>
        Danh sách các đơn đặt món <b><%= dishName %></b> trong khoảng thời gian từ <b><%= startDateStr %></b> đến <b><%= endDateStr %></b>.
    </div>
    <table class="detail-table">
        <thead>
        <tr>
            <th>STT</th>
            <th>Ngày</th>
            <th>Số lượng</th>
            <th>Tổng tiền (VNĐ)</th>
            <th></th>
        </tr>
        </thead>
        <tbody>
        <% if (details != null && !details.isEmpty()) { int i = 1; for (DishRevenueDetail detail : details) { %>
        <tr>
            <td><%= i++ %></td>
            <td><%= sdf.format(detail.getDate()) %></td>
            <td><%= detail.getQuantity() %></td>
            <td><%= String.format("%,.0f", detail.getTotalPrice()) %></td>
            <td>
                <a href="${pageContext.request.contextPath}/report/invoice?orderId=<%= detail.getOrder() != null ? detail.getOrder().getId() : "" %>" class="btn btn-detail">Xem hóa đơn</a>
            </td>
        </tr>
        <% } } else { %>
        <tr><td colspan="6">Không có dữ liệu chi tiết cho món ăn này trong khoảng thời gian đã chọn.</td></tr>
        <% } %>
        </tbody>
    </table>
</div>
</body>
</html>

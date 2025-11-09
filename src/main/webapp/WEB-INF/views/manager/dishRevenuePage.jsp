<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="java.util.List, com.restman.model.DishRevenue" %>
<%
    List<DishRevenue> revenues = (List<DishRevenue>) request.getAttribute("revenues");
    String startDate = (String) request.getAttribute("startDate");
    String endDate = (String) request.getAttribute("endDate");
    java.time.LocalDate now = java.time.LocalDate.now();
    if (startDate == null || startDate.isEmpty()) {
        startDate = "01/" + String.format("%02d", now.getMonthValue()) + "/" + now.getYear();
    }
    if (endDate == null || endDate.isEmpty()) {
        endDate = String.format("%02d/%02d/%d", now.getDayOfMonth(), now.getMonthValue(), now.getYear());
    }
%>
<!DOCTYPE html>
<html>
<head>
    <title>Thống kê doanh thu món ăn</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/static/css/base.css">
    <link rel="stylesheet" href="${pageContext.request.contextPath}/static/css/manager/dishRevenue.css">
    <link rel="stylesheet" href="${pageContext.request.contextPath}/static/css/manager/dishRevenueDetail.css">
    <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.4.0/css/all.min.css">
</head>
<body>
    <div class="container">
        <h2>Thống kê doanh thu món ăn</h2>
        <div class="home-desc" style="text-align:center; margin-bottom: 24px;">Xem thống kê doanh thu các món ăn trong khoảng thời gian bạn chọn.</div>
        <form method="get" class="date-filter-form">
            <label>Từ ngày: <input type="date" id="startDate" name="startDate" required value="<%= startDate %>" placeholder="dd-mm-yyyy"></label>
            <label>Đến ngày: <input type="date" id="endDate" name="endDate" required value="<%= endDate %>" placeholder="dd-mm-yyyy"></label>
            <button type="submit" class="btn btn-filter">Lọc</button>
        </form>
        <% if (revenues != null) { %>
        <div class="total-result">
            <% Integer totalCount = (Integer) request.getAttribute("totalCount"); %>
            <% if (totalCount != null) { %>
                Tổng số kết quả: <b><%= totalCount %></b>
            <% } %>
        </div>
        <table class="revenue-table">
            <thead>
                <tr>
                    <th>#</th>
                    <th>Ảnh</th>
                    <th>Tên món</th>
                    <th>Số lần gọi</th>
                    <th>Doanh thu (VNĐ)</th>
                    <th></th>
                </tr>
            </thead>
            <tbody>
                <% if (!revenues.isEmpty()) { int i = 1 + ((request.getAttribute("currentPage") != null ? (Integer)request.getAttribute("currentPage") - 1 : 0) * 10); for (DishRevenue item : revenues) { %>
                <tr>
                    <td><%= i++ %></td>
                    <td>
                        <% if (item.getImageUrl() != null && !item.getImageUrl().isEmpty()) { %>
                            <img src="<%= item.getImageUrl() %>" alt="Ảnh món" style="width:60px;height:60px;object-fit:cover;">
                        <% } else { %>
                            <span>Không có ảnh</span>
                        <% } %>
                    </td>
                    <td><%= item.getName() %></td>
                    <td><%= item.getTotalQuantity() %></td>
                    <td><%= String.format("%,.0f", item.getTotalRevenue()) %></td>
                    <td>
                        <a href="${pageContext.request.contextPath}/report/dish/detail?dishId=<%= item.getId() %>&startDate=<%= startDate %>&endDate=<%= endDate %>" class="btn btn-detail">Xem chi tiết</a>
                    </td>
                </tr>
                <% } } else { %>
                <tr><td colspan="6">Không có dữ liệu</td></tr>
                <% } %>
            </tbody>
        </table>
        <%-- Pagination controls --%>
        <div class="pagination">
            <%
                Integer currentPage = (Integer) request.getAttribute("currentPage");
                Integer totalPages = (Integer) request.getAttribute("totalPages");
                String startDateVal = (String) request.getAttribute("startDate");
                String endDateVal = (String) request.getAttribute("endDate");
                int limit = 10;
                if (currentPage != null && totalPages != null && totalPages > 1) {
                    int start = Math.max(1, currentPage - 2);
                    int end = Math.min(totalPages, currentPage + 2);
                    String baseUrl = "?startDate=" + (startDateVal != null ? startDateVal : "") + "&endDate=" + (endDateVal != null ? endDateVal : "") + "&limit=" + limit;
            %>
            <% if (currentPage > 1) { %>
                <a href="<%= baseUrl %>&page=<%= currentPage-1 %>" class="page-btn" title="Trang trước" target="_self"><i class="fa-solid fa-angle-left"></i></a>
            <% } %>
            <% for (int i = start; i <= end; i++) { %>
                <a href="<%= baseUrl %>&page=<%= i %>" class="page-btn<%= (i==currentPage?" active":"") %>" target="_self"><%= i %></a>
            <% } %>
            <% if (currentPage < totalPages) { %>
                <a href="<%= baseUrl %>&page=<%= currentPage+1 %>" class="page-btn" title="Trang sau" target="_self"><i class="fa-solid fa-angle-right"></i></a>
            <% } %>
            <% } %>
        </div>
        <% } %>
    </div>
</body>
</html>

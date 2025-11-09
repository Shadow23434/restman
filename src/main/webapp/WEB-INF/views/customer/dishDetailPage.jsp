<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="com.restman.model.Dish" %>
<%
    Dish dish = (Dish) request.getAttribute("dish");
    String status = dish.getStatus();
    String statusText = "Bán hết";
    String statusClass = "status-soldout";
    if (status != null && (status.equalsIgnoreCase("available") || status.equalsIgnoreCase("con san"))) {
        statusText = "Còn sẵn";
        statusClass = "status-available";
    }
    String description = dish.getDescription();
    int maxDescLength = 120;
    boolean isLongDesc = description != null && description.length() > maxDescLength;
    String shortDesc = isLongDesc ? description.substring(0, maxDescLength) + "..." : description;
%>
<!DOCTYPE html>
<html>
<head>
    <title>Chi tiết món ăn</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/static/css/base.css">
    <link rel="stylesheet" href="${pageContext.request.contextPath}/static/css/customer/dishDetail.css">
</head>

<body>
<div class="dish-detail-container">
    <div class="button-row"><button id="backBtn" class="btn" type="button" aria-label="Quay lại">Quay lại</button></div>
    <h2><%= dish.getName() %></h2>
    <% if (dish.getImageUrl() != null && !dish.getImageUrl().isEmpty()) { %>
        <img src="<%= dish.getImageUrl() %>" alt="<%= dish.getName() %>">
    <% } %>
    <div class="price">Giá: <%= String.format("%,.0f", dish.getPrice()) %> VNĐ</div>
    <div class="status <%= statusClass %>">Trạng thái: <%= statusText %></div>
    <p id="desc-short" style="<%= isLongDesc ? "" : "display:block;" %>"><%= shortDesc %>
        <% if (isLongDesc) { %>
            <button class="desc-toggle-btn" id="showMoreBtn" type="button">Xem thêm</button>
        <% } %>
    </p>
    <% if (isLongDesc) { %>
    <p id="desc-full" style="display:none;"><%= description %> <button class="desc-toggle-btn" id="showLessBtn" type="button">Ẩn bớt</button></p>
    <% } %>
</div>
<script>
    document.addEventListener('DOMContentLoaded', function() {
        var showMoreBtn = document.getElementById('showMoreBtn');
        var showLessBtn = document.getElementById('showLessBtn');
        var descShort = document.getElementById('desc-short');
        var descFull = document.getElementById('desc-full');
        var backBtn = document.getElementById('backBtn');
        if (showMoreBtn && descShort && descFull) {
            showMoreBtn.onclick = function() {
                descShort.style.display = 'none';
                descFull.style.display = 'block';
            };
        }
        if (showLessBtn && descShort && descFull) {
            showLessBtn.onclick = function() {
                descShort.style.display = 'block';
                descFull.style.display = 'none';
            };
        }
        if (backBtn) {
            backBtn.onclick = function() {
                try {
                    // If there's a previous history entry, go back. Otherwise go to app root.
                    if (window.history.length > 1) {
                        window.history.back();
                    } else {
                        window.location.href = '${pageContext.request.contextPath}/';
                    }
                } catch (e) {
                    window.location.href = '${pageContext.request.contextPath}/';
                }
            };
        }
    });
</script>
</body>
</html>

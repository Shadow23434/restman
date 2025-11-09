<%@ page contentType="text/html; charset=UTF-8" %>
<%@ page import="java.util.List" %>
<%@ page import="com.restman.model.Dish" %>
<%@ page import="java.nio.charset.StandardCharsets" %>

<!DOCTYPE html>
<html>
<head>
    <title>Tìm kiếm món ăn</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/static/css/base.css">
    <link rel="stylesheet" href="${pageContext.request.contextPath}/static/css/customer/searchDish.css">
    <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.4.0/css/all.min.css">
</head>
<body>
<div class="search-container">
    <h2 class="search-title"><i class="fa-solid fa-utensils"></i> Tìm kiếm món ăn</h2>
    <form id="searchForm" class="search-form" method="get" action="${pageContext.request.contextPath}/search">
        <div class="search-input-group">
            <input type="text" id="q" name="q" class="search-input" placeholder="Nhập tên món..." value="<%= request.getAttribute("q") != null ? request.getAttribute("q") : "" %>">
            <button type="submit" id="searchBtn" class="search-btn"><i class="fa fa-search"></i> Tìm kiếm</button>
        </div>
    </form>
    <% if (request.getAttribute("error") != null) { %>
        <div class="error-message"><%= request.getAttribute("error") %></div>
    <% } %>
    <div class="card-list">
        <% List<Dish> dishList = (List<Dish>)request.getAttribute("dishList");
           Integer currentPage = (Integer)request.getAttribute("currentPage");
           Integer totalPages = (Integer)request.getAttribute("totalPages");
           String q = (String)request.getAttribute("q");
           Integer limit = (Integer)request.getAttribute("limit");
           if (dishList != null) {
               if (dishList.isEmpty()) { %>
                   <div class="no-result">Không tìm thấy kết quả</div>
               <% } else {
                   for (Dish d : dishList) { %>
<a class="dish-card-link" href="${pageContext.request.contextPath}/dish-detail?id=<%= d.getId() %>">
    <div class="dish-card">
        <div class="dish-img-wrap" style="position:relative;">
            <div class="img-loading-spinner" style="position:absolute;top:50%;left:50%;transform:translate(-50%,-50%);display:block;width:40px;height:40px;">
                <i class="fa fa-spinner fa-spin fa-2x" style="color:#aaa;"></i>
            </div>
            <img class="dish-img" src="<%= d.getImageUrl() %>" alt="<%= d.getName() %>" style="display:none;">
        </div>
        <div class="dish-info">
            <div class="dish-name"><%= d.getName() %></div>
            <div class="dish-price"><%= String.format("%,.0f", d.getPrice()) %> đ</div>
        </div>
    </div>
</a>
               <%   }
               %>
               <% }
           }
        %>
    </div>
    <div class="pagination">
        <% if (totalPages != null && totalPages > 1 && currentPage != null) {
            String ctx = request.getContextPath();
            String baseUrl = ctx + "/search?q=" + (q != null ? java.net.URLEncoder.encode(q, StandardCharsets.UTF_8) : "");
        %>
        <% if (currentPage > 1) { %>
        <a href="<%= baseUrl %>&page=<%= currentPage-1 %>&limit=<%= limit %>" class="page-btn" title="Trang trước" target="_self"><i class="fa-solid fa-angle-left"></i></a>
        <% }
            int start = Math.max(1, currentPage-2), end = Math.min(totalPages, currentPage+2);
            for (int i = start; i <= end; i++) {
        %>
        <a href="<%= baseUrl %>&page=<%= i %>&limit=<%= limit %>" class="page-btn<%= (i==currentPage?" active":"") %>" target="_self"><%= i %></a>
        <% }
            if (currentPage < totalPages) { %>
        <a href="<%= baseUrl %>&page=<%= currentPage+1 %>&limit=<%= limit %>" class="page-btn" title="Trang sau" target="_self"><i class="fa-solid fa-angle-right"></i></a>
        <% } %>
        <% } %>
    </div>
</div>
<script>
const APP_CTX='${pageContext.request.contextPath}';
document.addEventListener('DOMContentLoaded', function() {
    document.querySelectorAll('.dish-img').forEach(function(img) {
        const spinner = img.parentElement.querySelector('.img-loading-spinner');
        img.addEventListener('load', function() {
            img.style.display = 'block';
            if (spinner) spinner.style.display = 'none';
        });
        img.addEventListener('error', function() {
            if (spinner) spinner.style.display = 'none';
            img.style.display = 'block';
            img.src = APP_CTX + '/static/img/no-image.png'; // fallback image
        });
        // Nếu ảnh đã cache, sự kiện load có thể không được gọi
        if (img.complete && img.naturalWidth !== 0) {
            img.style.display = 'block';
            if (spinner) spinner.style.display = 'none';
        }
    });
});
</script>
</body>
</html>

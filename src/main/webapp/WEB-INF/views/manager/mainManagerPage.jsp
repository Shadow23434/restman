<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Trang chủ quản lý</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/static/css/home.css">
    <link rel="stylesheet" href="${pageContext.request.contextPath}/static/css/base.css">
    <link rel="stylesheet" href="${pageContext.request.contextPath}/static/css/manager/mainManagerPage.css">
    <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/7.0.1/css/all.min.css"
          integrity="sha512-2SwdPD6INVrV/lHTZbO2nodKhrnDdJK9/kg2XD1r9uGqPo1cUbujc+IYdlYdEErWNu69gVcYgdxlmVmzTWnetw=="
          crossorigin="anonymous" referrerpolicy="no-referrer" />
</head>
<body>
<div class="home-container">
    <div class="home-title">Trang chủ của quản lý</div>
    <div class="home-desc">Quản lý, theo dõi doanh thu và các món ăn trong hệ thống.</div>
    <c:if test="${not empty manager}">
        <div class="manager-info">
            <h3>Thông tin quản lý</h3>
            <ul>
                <li><b>Họ tên:</b> ${manager.fullName}</li>
                <li><b>Email:</b> ${manager.email}</li>
                <li><b>Số điện thoại:</b> ${manager.phone}</li>
                <li><b>Vị trí:</b> ${manager.position}</li>
            </ul>
        </div>
    </c:if>
    <a href="${pageContext.request.contextPath}/report/dish" class="btn">Thống kê doanh thu món ăn</a>
</div>
<div id="toast"></div>
<script src="${pageContext.request.contextPath}/static/js/toast.js"></script>
<c:if test="${param.login == 'success'}">
    <script>
        console.log('Toast script running');
        toast({
            title: 'Thành công!',
            message: 'Đăng nhập thành công!',
            type: 'success',
            duration: 3000
        });
        // Delete param login=success from URL
        if (window.history.replaceState) {
            var url = new URL(window.location.href);
            url.searchParams.delete('login');
            window.history.replaceState({}, document.title, url.pathname + url.search);
        }
    </script>
</c:if>
</body>
</html>

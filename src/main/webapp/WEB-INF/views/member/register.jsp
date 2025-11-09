<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html>
<head>
    <title>Đăng ký</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/static/css/base.css">
    <link rel="stylesheet" href="${pageContext.request.contextPath}/static/css/register.css">
    <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/7.0.1/css/all.min.css"
          integrity="sha512-2SwdPD6INVrV/lHTZbO2nodKhrnDdJK9/kg2XD1r9uGqPo1cUbujc+IYdlYdEErWNu69gVcYgdxlmVmzTWnetw=="
          crossorigin="anonymous" referrerpolicy="no-referrer" />
</head>
<body>
<div class="register-form">
    <h2>Đăng ký tài khoản</h2>
    <form method="post" action="${pageContext.request.contextPath}/register">
        <label for="username">Tên đăng nhập:<span style="color:red">*</span></label>
        <input type="text" id="username" name="username" required placeholder="Nhập tên đăng nhập">
        <label for="password">Mật khẩu:<span style="color:red">*</span></label>
        <input type="password" id="password" name="password" required placeholder="Nhập mật khẩu">
        <label for="confirmPassword">Nhập lại mật khẩu:<span style="color:red">*</span></label>
        <input type="password" id="confirmPassword" name="confirmPassword" required placeholder="Nhập lại mật khẩu">
        <label for="fullName">Họ tên:<span style="color:red">*</span></label>
        <input type="text" id="fullName" name="fullName" required placeholder="Nhập họ tên">
        <label for="email">Email:<span style="color:red">*</span></label>
        <input type="email" id="email" name="email" required placeholder="Nhập email">
        <label for="phone">Số điện thoại:</label>
        <input type="text" id="phone" name="phone" placeholder="Nhập số điện thoại">
        <label for="birthDate">Ngày sinh:<span style="color:red">*</span></label>
        <input type="date" id="birthDate" name="birthDate" required placeholder="Chọn ngày sinh">
        <label for="address">Địa chỉ:</label>
        <input type="text" id="address" name="address" placeholder="Nhập địa chỉ">
        <button class="btn" type="submit">Đăng ký</button>
    </form>
    <div id="toast"></div>
    <div class="login-link">
        <span>Đã có tài khoản? </span>
        <a href="${pageContext.request.contextPath}/login">Đăng nhập</a>
    </div>
</div>
<script src="${pageContext.request.contextPath}/static/js/toast.js"></script>
<c:if test="${not empty error}">
    <script>
        toast({
            title: 'Lỗi!',
            message: '${error}',
            type: 'error',
            duration: 3000
        });
    </script>
</c:if>

<c:if test="${param.register == 'success'}">
    <script>
        toast({
            title: 'Thành công!',
            message: 'Đăng ký thành công! Vui lòng đăng nhập.',
            type: 'success',
            duration: 3000
        });
        // Delete param success=1 from URL
        if (window.history.replaceState) {
            var url = new URL(window.location.href);
            url.searchParams.delete('success');
            window.history.replaceState({}, document.title, url.pathname + url.search);
        }
    </script>
</c:if>
</body>
</html>

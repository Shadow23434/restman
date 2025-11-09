<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html>
<head>
    <title>Đăng nhập</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/static/css/base.css">
    <link rel="stylesheet" href="${pageContext.request.contextPath}/static/css/login.css">
    <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/7.0.1/css/all.min.css"
          integrity="sha512-2SwdPD6INVrV/lHTZbO2nodKhrnDdJK9/kg2XD1r9uGqPo1cUbujc+IYdlYdEErWNu69gVcYgdxlmVmzTWnetw=="
          crossorigin="anonymous" referrerpolicy="no-referrer" />
</head>
<body>
<div class="login-form">
    <h2>Đăng nhập</h2>
    <form method="post" action="${pageContext.request.contextPath}/login">
        <label for="username">Tên đăng nhập:</label>
        <input type="text" id="username" name="username">
        <label for="password">Mật khẩu:</label>
        <input type="password" id="password" name="password">
        <button class="btn" type="submit">Đăng nhập</button>
    </form>
    <div class="error">
        ${error != null ? error : ''}
    </div>
    <div class="register-link">
        <span>Chưa có tài khoản? </span>
        <a href="${pageContext.request.contextPath}/register"> Đăng ký</a>
    </div>
</div>
<div id="toast"></div>
<script src="${pageContext.request.contextPath}/static/js/toast.js"></script>
</body>
</html>

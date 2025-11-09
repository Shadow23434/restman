<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<html>
<head>
    <title>Hóa đơn</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/static/css/base.css">
    <link rel="stylesheet" href="${pageContext.request.contextPath}/static/css/manager/invoice.css">
</head>
<body>
<div class="container">
    <button type="button" onclick="history.back()" class="btn btn-back" style="margin-bottom:16px;">
        <i class="fa fa-arrow-left"></i> Quay lại
    </button>
    <h2 style="text-align:center; margin-bottom: 24px;">HÓA ĐƠN THANH TOÁN</h2>
    <table class="info-table">
        <tr>
            <td style="width:50%; vertical-align:top;">
                <div><b>Mã hóa đơn:</b> ${invoice.id}</div>
                <div><b>Khách hàng:</b> ${invoice.customer.fullName}</div>
                <div><b>Nhân viên bán hàng:</b> ${invoice.salesStaff.fullName}</div>
            </td>
            <td style="width:50%; text-align:right; vertical-align:top;">
                <div><b>Ngày lập:</b> <jsp:useBean id="invoice" scope="request" type="com.restman.model.Invoice"/>
                <fmt:formatDate value="${invoice.invoiceDate}" pattern="dd/MM/yyyy"/></div>
            </td>
        </tr>
    </table>

    <h3 style="margin: 24px 0 12px 0;">Chi tiết hóa đơn</h3>
    <table class="details-table">
        <thead>
        <tr>
            <th>STT</th>
            <th>Tên món/Combo</th>
            <th>Loại</th>
            <th>Đơn giá</th>
            <th>Số lượng</th>
            <th>Thành tiền</th>
        </tr>
        </thead>
        <tbody>
        <c:forEach var="od" items="${invoice.orderDetails}" varStatus="stt">
            <tr>
                <td>${stt.index + 1}</td>
                <td>
                    <c:choose>
                        <c:when test="${not empty od.dish}">${od.dish.name}</c:when>
                        <c:when test="${not empty od.combo}">${od.combo.comboName}</c:when>
                        <c:otherwise>---</c:otherwise>
                    </c:choose>
                </td>
                <td>
                    <c:choose>
                        <c:when test="${not empty od.dish}">Món lẻ</c:when>
                        <c:when test="${not empty od.combo}">Combo</c:when>
                        <c:otherwise>---</c:otherwise>
                    </c:choose>
                </td>
                <td>
                    <c:choose>
                        <c:when test="${not empty od.dish}"><fmt:formatNumber value="${od.dish.price}" type="number" minFractionDigits="0" maxFractionDigits="0"/></c:when>
                        <c:when test="${not empty od.combo}"><fmt:formatNumber value="${od.combo.price}" type="number" minFractionDigits="0" maxFractionDigits="0"/></c:when>
                        <c:otherwise>---</c:otherwise>
                    </c:choose>
                </td>
                <td>${od.quantity}</td>
                <td>
                    <c:choose>
                        <c:when test="${not empty od.dish}"><fmt:formatNumber value="${od.dish.price * od.quantity}" type="number" minFractionDigits="0" maxFractionDigits="0"/></c:when>
                        <c:when test="${not empty od.combo}"><fmt:formatNumber value="${od.combo.price * od.quantity}" type="number" minFractionDigits="0" maxFractionDigits="0"/></c:when>
                        <c:otherwise>---</c:otherwise>
                    </c:choose>
                </td>
            </tr>
        </c:forEach>
        </tbody>
    </table>

    <table class="summary" style="margin-top: 24px;">
        <tr><td><b>Tổng tiền:</b></td><td><fmt:formatNumber value="${invoice.totalPrice}" type="number" minFractionDigits="0" maxFractionDigits="0"/></td></tr>
        <tr><td><b>Giảm giá:</b></td><td><fmt:formatNumber value="${invoice.discount * 100}" type="number" minFractionDigits="0" maxFractionDigits="0"/>%</td></tr>
        <tr><td><b>Thuế:</b></td><td><fmt:formatNumber value="${invoice.tax * 100}" type="number" minFractionDigits="0" maxFractionDigits="0"/>%</td></tr>
        <tr><td><b>Thành tiền:</b></td>
            <td><b>
                <fmt:formatNumber
                    value="${(invoice.totalPrice - invoice.totalPrice * invoice.discount) + (invoice.totalPrice * invoice.tax)}"
                    type="number" minFractionDigits="0" maxFractionDigits="0"/>
            </b></td>
        </tr>
    </table>
</div>
</body>
</html>

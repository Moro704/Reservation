<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
    <c:if test="${not empty error}">
    <p style="color:red;">${error}</p>
</c:if>
<form action="client/verify-otp" method="post">
    <input type="hidden" name="telephone" value="${telephone}">
    <input type="text" name="code" placeholder="6 chiffres" required>
    <button type="submit">Valider OTP</button>
</form>
</body>
</html>
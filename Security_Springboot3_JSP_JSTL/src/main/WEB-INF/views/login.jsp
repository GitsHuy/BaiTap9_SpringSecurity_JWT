<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<!DOCTYPE html>
<html>
<head>
    <title>Login</title>
</head>
<body>
<div align="center">
    <h2>Please Login</h2>
    <c:if test="${param.error != null}">
        <p style="color:red;">Invalid username or password.</p>
    </c:if>
    <c:if test="${param.logout != null}">
        <p>You have been logged out.</p>
    </c:if>

    <form action="<c:url value='/login' />" method="post">
        <p>Email: <input type="text" name="username" required /></p>
        <p>Password: <input type="password" name="password" required /></p>
        <input type="hidden" name="${_csrf.parameterName}" value="${_csrf.token}"/>
        <p><input type="submit" value="Login" /></p>
    </form>
</div>
</body>
</html>
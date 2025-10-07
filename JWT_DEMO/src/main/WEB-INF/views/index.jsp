<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="sec" uri="http://www.springframework.org/security/tags" %>

<!DOCTYPE html>
<html>
<head>
    <title>Product Manager (JSP)</title>
</head>
<body>
<div align="center">
    <sec:authorize access="isAuthenticated()">
        Welcome <b><sec:authentication property="principal.username" /></b>
        <i><sec:authentication property="principal.authorities" /></i>
        <form action="<c:url value='/logout' />" method="post" style="display:inline;">
            <input type="submit" value="Logout" />
        </form>
    </sec:authorize>

    <h1>Product Manager</h1>
    <sec:authorize access="hasAnyAuthority('ADMIN', 'CREATOR')">
        <h3><a href="<c:url value='/new' />">Create New Product</a></h3>
    </sec:authorize>

    <br/>
    <table border="1" cellpadding="10">
        <thead>
            <tr>
                <th>Product ID</th>
                <th>Name</th>
                <th>Brand</th>
                <th>Made In</th>
                <th>Price</th>
                <sec:authorize access="hasAnyAuthority('ADMIN', 'EDITOR')">
                    <th>Actions</th>
                </sec:authorize>
            </tr>
        </thead>
        <tbody>
            <c:forEach var="product" items="${listProducts}">
                <tr>
                    <td>${product.id}</td>
                    <td>${product.name}</td>
                    <td>${product.brand}</td>
                    <td>${product.madein}</td>
                    <td>${product.price}</td>
                    <sec:authorize access="hasAnyAuthority('ADMIN', 'EDITOR')">
                        <td>
                            <a href="<c:url value='/edit/${product.id}' />">Edit</a>
                            &nbsp;&nbsp;
                            <sec:authorize access="hasAuthority('ADMIN')">
                                <a href="<c:url value='/delete/${product.id}' />">Delete</a>
                            </sec:authorize>
                        </td>
                    </sec:authorize>
                </tr>
            </c:forEach>
        </tbody>
    </table>
</div>
</body>
</html>
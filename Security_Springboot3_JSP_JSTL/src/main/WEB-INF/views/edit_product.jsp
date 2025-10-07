<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>

<!DOCTYPE html>
<html>
<head>
    <title>Edit Product</title>
</head>
<body>
<div align="center">
    <h1>Edit Product</h1>
    <br/>
    <form:form action="/save" modelAttribute="product" method="post">
        <table border="0" cellpadding="10">
            <tr>
                <td>Product ID:</td>
                <td><form:input path="id" readonly="true" /></td>
            </tr>
            <tr>
                <td>Product Name:</td>
                <td><form:input path="name" /></td>
            </tr>
            <tr>
                <td>Brand:</td>
                <td><form:input path="brand" /></td>
            </tr>
            <tr>
                <td>Made in:</td>
                <td><form:input path="madein" /></td>
            </tr>
            <tr>
                <td>Price:</td>
                <td><form:input path="price" /></td>
            </tr>
            <tr>
                <td colspan="2"><button type="submit">Save</button></td>
            </tr>
        </table>
    </form:form>
</div>
</body>
</html>
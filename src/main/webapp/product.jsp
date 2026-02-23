<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <link rel="stylesheet" type="text/css" href="${pageContext.request.contextPath}/css/style.css">
    <title>Product</title>
</head>
<body>
    <h1><c:out value = "${product.name}"/></h1>
    <p><c:out value = "${product.description}"/></p>
    <p><c:out value = "${product.price} руб/кг"/></p>
</body>
</html>

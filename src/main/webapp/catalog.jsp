<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>

<html>
<head>
    <title>Catalog</title>
</head>
<body>

<h1>Catalog</h1>
    <ul>
        <c:forEach var="product" items="${products}">
        <li>
            ${product.name}
        </li>
        </c:forEach>
    </ul>

</body>
</html>

<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>

<html>
<head>
    <link rel="stylesheet" type="text/css" href="${pageContext.request.contextPath}/css/style.css">
    <title>Catalog</title>
</head>
<body>

<h1>Catalog</h1>

    <ul>
        <c:forEach var="product" items="${products}">
        <li>
            ${product.name} ${product.price}
                <a href="product?id=${product.id}"><input type="submit" value="Карточка товара"></a>
            <form action="cart?id=${product.id}" method="post">
                <input type="submit" value="Добавить в корзину">
            </form>
        </li>
        </c:forEach>
    </ul>

</body>
</html>

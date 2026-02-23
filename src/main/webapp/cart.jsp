<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
  <link rel="stylesheet" type="text/css" href="${pageContext.request.contextPath}/css/style.css">
  <title>Cart</title>
</head>
<body>
  <h1>My Cart</h1>
  <ul>
    <c:forEach var="product" items="${cart}">
      <li>
        ${product.name} ${product.price}
      </li>
    </c:forEach>
  </ul>
</body>
</html>

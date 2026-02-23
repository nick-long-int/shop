<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
  <link rel="stylesheet" type="text/css" href="${pageContext.request.contextPath}/css/style.css">
  <title>Add product</title>
</head>
<body>

  <h1>Add new product</h1>
  <form action="add" method="post">
    Name:<br>
    <input type="text" name="name"> <br>
    Description:<br>
    <input type="text" name="description"><br>
    Price:<br>
    <input type="text" name="price"><br>
    <input type="submit" value="Сохранить">
  </form>

</body>
</html>

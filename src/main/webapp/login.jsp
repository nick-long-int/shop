
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <link rel="stylesheet" type="text/css" href="${pageContext.request.contextPath}/css/style.css">
    <title>Login</title>
</head>
<body>

<h1>Login</h1>
<form action="login" method="post">
    Логин:<br>
    <input type="text" name="username"><br>
    Пароль:<br>
    <input type="password" name="password"><br>
    <input type="submit" value="login">
</form>

</body>
</html>

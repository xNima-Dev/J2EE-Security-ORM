<%--
  Created by IntelliJ IDEA.
  User: hp
  Date: 07/08/2026
  Time: 12:29 pm
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Title</title>
</head>
<body>
<h1>Login</h1>
<form action="${pageContext.request.contextPath}" method="post">
    <table>
        <tr>
            <th>Username:</th>
            <td><input type="text" name="username"/></td>
        </tr>
        <tr>
            <th>Password:</th>
            <td><input type="password" name="password"/></td>
        </tr>
        <tr>
            <td></td>
            <td><input type="submit" value="Login"/></td>
        </tr>
    </table>
</form>
</body>
</html>

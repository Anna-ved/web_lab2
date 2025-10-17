<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page pageEncoding="UTF-8" %>
<%
    response.setCharacterEncoding("UTF-8");
    String errorMessage = (String) request.getAttribute("errorMessage");
    if (errorMessage == null) {
        errorMessage = "Произошла ошибка при обработке запроса";
    }
%>
<html>
<head>
    <meta charset="UTF-8">
    <title>Error</title>
</head>
<body>
<center>
    <h1>Error</h1>
    <h2><%= errorMessage %></h2>
</center>
</body>
</html>
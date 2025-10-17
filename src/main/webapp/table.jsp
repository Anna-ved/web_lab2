<%@ page import="by.rozze.web2.model.Point" %>
<%@ page import="java.util.List" %>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <meta charset="utf-8" />
    <meta name="author" content="Ведерникова Анна" />
    <meta
            name="keywords"
            content="попадание точки в заданную область, лабораторная работа по веб-программированию"
    />
    <title>Лабораторная работа №2 по веб-программированию</title>
    <link rel="stylesheet" href="style/table.css" />
</head>
<body>
<form class="validation-info">
    <table id="table">
        <thead>
        <tr>
            <th>X</th>
            <th>Y</th>
            <th>R</th>
            <th>Текущее время</th>
            <th>Время работы скрипта</th>
            <th>Результат</th>
        </tr>
        </thead>
        <tbody>
        <%
            @SuppressWarnings("unchecked")
            List<Point> results = (List<Point>) session.getAttribute("results");

            if (results != null && !results.isEmpty()) {
                for (int i = results.size() - 1; i >= 0; i--) {
                    Point point = results.get(i);
        %>
        <tr>
            <td><%= point.getX() %></td>
            <td><%= point.getY() %></td>
            <td><%= point.getR() %></td>
            <td><%= point.getTimestamp()%></td>
            <td><%= point.getWorkTime()%> мс</td>
            <td style="color: <%= point.isHit() ? "green" : "red" %>">
                <%= point.isHit() ? "✓" : "✗" %>
            </td>
        </tr>
        <%
                }
            }
        %>
        </tbody>
    </table>
    <input type="button" class="home" onclick="window.location.href='index.jsp'" value="Вернуться" />
</form>
</body>
</html>

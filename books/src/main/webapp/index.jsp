<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <link rel="stylesheet" href="css/style.css">
    <meta charset="UTF-8">
    <title>Student Groups System</title>
</head>
<body>
    <h1>Welcome to the Student Groups Management System</h1>
<%
    String username = (String) session.getAttribute("user");
    if (username != null) {
%>
    <p>Welcome, <b><%= username %></b> | <a href="logout">Logout</a></p>
<%
    }
%>

    <h2 class="section-title">Навигация</h2>
    <div class="nav-buttons">
        <a href="groups" class="nav-btn">Groups</a>
        <a href="specialities" class="nav-btn">Specialities</a>
        <a href="qualifications" class="nav-btn">Qualifications</a>
        <a href="forms" class="nav-btn">Forms of Education</a>
    </div>

</body>
</html>

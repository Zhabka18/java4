<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Specialities</title>
    <link rel="stylesheet" href="css/style.css">
</head>
<body>
<h1>Specialities List</h1>

<p>
    <form method="get" action="specialities">
        <input type="hidden" name="action" value="openAdd">
        <button type="submit">Add New Speciality</button>
    </form>
</p>

<table border="1">
    <tr>
        <th>ID</th>
        <th>Name</th>
        <th>Profile</th>
        <th>Actions</th>
    </tr>

    <c:forEach var="s" items="${specialities}">
        <tr>
            <td>${s.id}</td>
            <td>${s.nameSpeciality}</td>
            <td>${s.profile}</td>
            <td>
                <form method="post" action="specialities" style="display:inline;">
                    <input type="hidden" name="action" value="delete">
                    <input type="hidden" name="id" value="${s.id}">
                    <button type="submit" onclick="return confirm('Delete this speciality?');">Delete</button>
                </form>
                <form method="get" action="specialities" style="display:inline;">
                    <input type="hidden" name="action" value="edit">
                    <input type="hidden" name="id" value="${s.id}">
                    <button type="submit">Edit</button>
                </form>
            </td>
        </tr>
    </c:forEach>
</table>

<p><a href="index.jsp">← Back to Home</a></p>

</body>
</html>

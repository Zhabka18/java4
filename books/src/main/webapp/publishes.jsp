<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Publishers</title>
    <link rel="stylesheet" href="css/style.css">
</head>

<body>
<h1>Publishers List</h1>

<!-- ===== ADD BUTTON ===== -->
<p>
<form method="get" action="publishes">
    <input type="hidden" name="action" value="openAdd">
    <button type="submit">Add New Publisher</button>
</form>
</p>

<!-- ===== PUBLISHERS TABLE ===== -->
<table border="1">
    <thead>
    <tr>
        <th>ID</th>
        <th>Name</th>
        <th>Address</th>
        <th>Website</th>
        <th>Actions</th>
    </tr>
    </thead>

    <tbody>
    <c:forEach var="p" items="${publishes}">
        <tr>
            <td>${p.id}</td>
            <td>${p.namePublish}</td>
            <td>${p.address}</td>
            <td>
                <c:if test="${not empty p.site}">
                    <a href="${p.site}" target="_blank">${p.site}</a>
                </c:if>
                <c:if test="${empty p.site}">
                    —
                </c:if>
            </td>
            <td>
                <!-- DELETE BUTTON -->
                <form method="post" action="publishes" style="display:inline;">
                    <input type="hidden" name="action" value="delete">
                    <input type="hidden" name="id" value="${p.id}">
                    <button type="submit"
                            onclick="return confirm('Delete this publisher?');">
                        Delete
                    </button>
                </form>

                <!-- EDIT BUTTON -->
                <form method="get" action="publishes" style="display:inline;">
                    <input type="hidden" name="action" value="edit">
                    <input type="hidden" name="id" value="${p.id}">
                    <button type="submit">Edit</button>
                </form>
            </td>
        </tr>
    </c:forEach>
    </tbody>
</table>

<!-- ===== BACK LINK ===== -->
<p>
    <a href="index.jsp">← Back to Home</a>
</p>

</body>

</html>
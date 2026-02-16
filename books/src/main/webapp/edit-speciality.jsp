<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="com.example.studentgroups.model.Speciality" %>
<%
    Speciality speciality = (Speciality) request.getAttribute("speciality");
%>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Edit Speciality</title>
    <link rel="stylesheet" href="css/style.css">
</head>
<body>

<h1>Edit Speciality</h1>

<form method="post" action="specialities">
    <input type="hidden" name="action" value="update">
    <input type="hidden" name="id" value="<%= speciality.getId() %>">

    <label>Name:
        <input type="text" name="nameSpeciality" value="<%= speciality.getNameSpeciality() %>" required>
    </label><br>

    <label>Profile:
        <input type="text" name="profile" value="<%= speciality.getProfile() %>" required>
    </label><br>

    <button type="submit">Save</button>
</form>

<p><a href="specialities">← Back to List</a></p>

</body>
</html>

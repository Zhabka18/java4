<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="com.example.studentgroups.model.Qualification" %>
<%
    Qualification qualification = (Qualification) request.getAttribute("qualification");
%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Edit Qualification</title>
    <link rel="stylesheet" href="css/style.css">
</head>
<body>

<h1>Edit Qualification</h1>

<form method="post" action="qualifications">
    <input type="hidden" name="id" value="<%= qualification.getId() %>">
    <label>Name:
        <input type="text" name="nameQualification" value="<%= qualification.getNameQualification() %>" required>
    </label><br>
    <button type="submit">Update</button>
</form>

<p><a href="qualifications">← Back to Qualifications</a></p>

</body>
</html>

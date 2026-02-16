<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="com.example.studentgroups.model.FormEducation" %>
<%
    FormEducation form = (FormEducation) request.getAttribute("formeducation");
%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Edit Form of Education</title>
    <link rel="stylesheet" href="css/style.css">
</head>
<body>

<h1>Edit Form of Education</h1>

<form method="post" action="forms">
    <input type="hidden" name="id" value="<%= form.getId() %>">
    <label>Name:
        <input type="text" name="nameForm" value="<%= form.getNameForm() %>" required>
    </label><br>
    <button type="submit">Update</button>
</form>

<p><a href="forms">← Back to Forms of Education</a></p>

</body>
</html>

<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="com.example.studentgroups.model.FormEducation" %>
<%@ page import="java.util.List" %>
<!DOCTYPE html>
<html>
<head>
    <link rel="stylesheet" href="css/style.css">
    <meta charset="UTF-8">
    <title>Forms of Education</title>
</head>
<body>
<h1>Forms of Education</h1>

<table border="1">
    <tr>
        <th>ID</th>
        <th>Name</th>
        <th>Action</th>
    </tr>
    <%
        List<FormEducation> forms = (List<FormEducation>) request.getAttribute("forms");
        for (FormEducation f : forms) {
    %>
    <tr>
        <td><%= f.getId() %></td>
        <td><%= f.getNameForm() %></td>
        <td>
            <form method="post" action="forms" style="display:inline;">
                <input type="hidden" name="action" value="delete">
                <input type="hidden" name="id" value="<%= f.getId() %>">
                <button type="submit" onclick="return confirm('Delete this form?');">Delete</button>
            </form>
        </td>
    </tr>
    <% } %>
</table>

<h2>Add New Form of Education</h2>
<form method="post" action="forms">
    <label>Name: <input type="text" name="nameForm" required></label><br>
    <button type="submit">Add</button>
</form>
<p>
    <form method="get" action="forms">
        <input type="hidden" name="action" value="openAdd">
        <button type="submit">Add New Speciality</button>
    </form>
</p>

<p><a href="index.jsp">← Back to Home</a></p>
</body>
</html>

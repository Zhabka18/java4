<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="com.example.studentgroups.model.FormEducation" %>
<%@ page import="java.util.List" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Forms of Education</title>
    <link rel="stylesheet" href="css/style.css">
</head>
<body>

<h1>Forms of Education</h1>

<p>
    <form method="get" action="forms">
        <input type="hidden" name="action" value="add">
        <button type="submit">Add New Form</button>
    </form>
</p>

<table border="1">
    <tr>
        <th>ID</th>
        <th>Name</th>
        <th>Actions</th>
    </tr>

    <%
        List<FormEducation> forms = (List<FormEducation>) request.getAttribute("formeducations");
        for (FormEducation form : forms) {
    %>
    <tr>
        <td><%= form.getId() %></td>
        <td><%= form.getNameForm() %></td>
        <td>
            <form method="get" action="forms" style="display:inline;">
                <input type="hidden" name="action" value="edit">
                <input type="hidden" name="id" value="<%= form.getId() %>">
                <button type="submit">Edit</button>
            </form>
            <form method="get" action="forms" style="display:inline;">
                <input type="hidden" name="action" value="delete">
                <input type="hidden" name="id" value="<%= form.getId() %>">
                <button type="submit" onclick="return confirm('Are you sure?');">Delete</button>
            </form>
        </td>
    </tr>
    <%
        }
    %>
</table>

<p><a href="index.jsp">← Back to Home</a></p>

</body>
</html>

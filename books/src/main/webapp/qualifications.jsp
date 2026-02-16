<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="com.example.studentgroups.model.Qualification" %>
<%@ page import="java.util.List" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Qualifications</title>
    <link rel="stylesheet" href="css/style.css">
</head>
<body>
<p><a href="index.jsp">← Back to Home</a></p>
<h1>Qualifications</h1>

<p>
    <form method="get" action="qualifications">
        <input type="hidden" name="action" value="add">
        <button type="submit">Add New Qualification</button>
    </form>
</p>

<table border="1">
    <tr>
        <th>ID</th>
        <th>Name</th>
        <th>Action</th>
    </tr>

    <%
        List<Qualification> qualifications = (List<Qualification>) request.getAttribute("qualifications");
        for (Qualification q : qualifications) {
    %>
    <tr>
        <td><%= q.getId() %></td>
        <td><%= q.getNameQualification() %></td>
        <td>
            <form method="get" action="qualifications" style="display:inline;">
                <input type="hidden" name="action" value="edit">
                <input type="hidden" name="id" value="<%= q.getId() %>">
                <button type="submit">Edit</button>
            </form>
            <form method="get" action="qualifications" style="display:inline;">
                <input type="hidden" name="action" value="delete">
                <input type="hidden" name="id" value="<%= q.getId() %>">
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

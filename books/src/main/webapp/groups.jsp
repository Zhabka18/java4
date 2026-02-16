<%@ page contentType="text/html;charset=UTF-8" language="java" pageEncoding="UTF-8" %>
<%@ page import="com.example.studentgroups.model.Group" %>
<%@ page import="java.util.List" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <link rel="stylesheet" href="css/style.css">
    <meta charset="UTF-8">
    <title>Groups</title>
</head>
<body>
<h1>Group List</h1>

<h2>Search Groups</h2>
<form method="get" action="groups">
    <label>Faculty: <input type="text" name="faculty"></label>
    <label>Name: <input type="text" name="name"></label>
    <label>Course: <input type="number" name="course" min="1"></label>
    <button type="submit">Search</button>
    <a href="groups">Reset</a>
</form>

<table border="1">
    <tr>
        <th>ID</th>
        <th>Faculty</th>
        <th>Name</th>
        <th>Course</th>
        <th>Student Count</th>
        <th>Subgroups</th>
        <th>Actions</th>
    </tr>
    <%
        List<Group> groups = (List<Group>) request.getAttribute("groups");
        if (groups != null && !groups.isEmpty()) {
            for (Group group : groups) {
    %>
    <tr>
        <td><%= group.getId() %></td>
        <td><%= group.getFaculty() %></td>
        <td><%= group.getName() %></td>
        <td><%= group.getCourse() %></td>
        <td><%= group.getCountStudent() %></td>
        <td><%= group.getCountSubgroup() %></td>
        <td>
            <form method="post" action="groups" style="display:inline;">
                <input type="hidden" name="action" value="delete">
                <input type="hidden" name="id" value="<%= group.getId() %>">
                <button type="submit" onclick="return confirm('Are you sure?');">Delete</button>
            </form>
            <form method="get" action="edit-group" style="display:inline;">
                <input type="hidden" name="id" value="<%= group.getId() %>">
                <button type="submit">Edit</button>
            </form>
        </td>
    </tr>
    <%
            }
        } else {
    %>
    <tr><td colspan="7">No groups available.</td></tr>
    <%
        }
    %>
</table>

<p>
    <form method="get" action="groups">
        <input type="hidden" name="action" value="openAdd">
        <button type="submit">Add New Group</button>
    </form>
</p>

<p><a href="index.jsp">← Back to Home</a></p>
</body>
</html>

<%@ page contentType="text/html;charset=UTF-8" language="java" pageEncoding="UTF-8" %>
<%@ page import="com.example.books.model.Author" %>
<%@ page import="java.util.List" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<!DOCTYPE html>
<html lang="en">
<head>
    <link rel="stylesheet" href="css/style.css">
    <meta charset="UTF-8">
    <title>Authors</title>
</head>

<body>
<h1>Author List</h1>

<!-- ===== SEARCH FORM ===== -->
<h2>Search Authors</h2>
<form method="get" action="authors">
    <label>
        First Name:
        <input type="text" name="firstname">
    </label>

    <label>
        Last Name:
        <input type="text" name="lastname">
    </label>

    <button type="submit">Search</button>
    <a href="authors">Reset</a>
</form>

<!-- ===== AUTHORS TABLE ===== -->
<table border="1">
    <thead>
    <tr>
        <th>ID</th>
        <th>First Name</th>
        <th>Last Name</th>
        <th>Actions</th>
    </tr>
    </thead>

    <tbody>
    <%
        List<Author> authors = (List<Author>) request.getAttribute("authors");

        if (authors != null && !authors.isEmpty()) {
            for (Author author : authors) {
    %>
    <tr>
        <td><%= author.getId() %></td>
        <td><%= author.getFirstname() %></td>
        <td><%= author.getLastname() %></td>
        <td>
            <!-- DELETE BUTTON -->
            <form method="post" action="authors" style="display:inline;">
                <input type="hidden" name="action" value="delete">
                <input type="hidden" name="id" value="<%= author.getId() %>">
                <button type="submit"
                        onclick="return confirm('Are you sure?');">
                    Delete
                </button>
            </form>

            <!-- EDIT BUTTON -->
            <form method="get" action="edit-author" style="display:inline;">
                <input type="hidden" name="id" value="<%= author.getId() %>">
                <button type="submit">Edit</button>
            </form>
        </td>
    </tr>
    <%
        }
    } else {
    %>
    <tr>
        <td colspan="4" style="text-align: center;">
            No authors available.
        </td>
    </tr>
    <%
        }
    %>
    </tbody>
</table>

<!-- ===== ADD BUTTON ===== -->
<p>
<form method="get" action="authors">
    <input type="hidden" name="action" value="openAdd">
    <button type="submit">Add New Author</button>
</form>
</p>

<!-- ===== BACK LINK ===== -->
<p>
    <a href="index.jsp">← Back to Home</a>
</p>
</body>

</html>
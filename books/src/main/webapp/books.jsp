<%@ page contentType="text/html;charset=UTF-8" language="java" pageEncoding="UTF-8" %>
<%@ page import="com.example.books.model.Book" %>
<%@ page import="java.util.List" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<!DOCTYPE html>
<html lang="en">
<head>
    <link rel="stylesheet" href="css/style.css">
    <meta charset="UTF-8">
    <title>Books</title>
</head>

<body>
<h1>Book List</h1>

<!-- ===== SEARCH FORM ===== -->
<h2>Search Books</h2>
<form method="get" action="books">
    <label>
        Title:
        <input type="text" name="title">
    </label>

    <label>
        Code:
        <input type="text" name="code">
    </label>

    <label>
        Year Publish:
        <input type="number" name="yearpublish">
    </label>

    <label>
        Status:
        <input type="text" name="status">
    </label>

    <button type="submit">Search</button>
    <a href="books">Reset</a>
</form>

<!-- ===== BOOKS TABLE ===== -->
<table border="1">
    <thead>
    <tr>
        <th>ID</th>
        <th>Title</th>
        <th>Code</th>
        <th>Author ID</th>
        <th>Publish ID</th>
        <th>Year Publish</th>
        <th>Count Page</th>
        <th>Price</th>
        <th>Hardcover</th>
        <th>Status</th>
        <th>Actions</th>
    </tr>
    </thead>

    <tbody>
    <%
        List<Book> books = (List<Book>) request.getAttribute("books");

        if (books != null && !books.isEmpty()) {
            for (Book book : books) {
    %>
    <tr>
        <td><%= book.getId() %></td>
        <td><%= book.getTitle() %></td>
        <td><%= book.getCode() %></td>
        <td><%= book.getAuthorId() %></td>
        <td><%= book.getPublishId() %></td>
        <td><%= book.getYearPublish() %></td>
        <td><%= book.getCountPage() %></td>
        <td><%= book.getPrice() %></td>
        <td><%= book.isHardcover() ? "Yes" : "No" %></td>
        <td><%= book.getStatus() %></td>
        <td>
            <!-- DELETE BUTTON -->
            <form method="post" action="books" style="display:inline;">
                <input type="hidden" name="action" value="delete">
                <input type="hidden" name="id" value="<%= book.getId() %>">
                <button type="submit"
                        onclick="return confirm('Are you sure?');">
                    Delete
                </button>
            </form>

            <!-- EDIT BUTTON -->
            <form method="get" action="edit-book" style="display:inline;">
                <input type="hidden" name="id" value="<%= book.getId() %>">
                <button type="submit">Edit</button>
            </form>
        </td>
    </tr>
    <%
        }
    } else {
    %>
    <tr>
        <td colspan="11" style="text-align: center;">
            No books available.
        </td>
    </tr>
    <%
        }
    %>
    </tbody>
</table>

<!-- ===== ADD BUTTON ===== -->
<p>
<form method="get" action="books">
    <input type="hidden" name="action" value="openAdd">
    <button type="submit">Add New Book</button>
</form>
</p>

<!-- ===== BACK LINK ===== -->
<p>
    <a href="index.jsp">← Back to Home</a>
</p>
</body>

</html>
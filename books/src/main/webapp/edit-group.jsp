<%@ page contentType="text/html;charset=UTF-8" language="java" pageEncoding="UTF-8" %>
<%@ page import="com.example.studentgroups.model.Group" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%
    Group group = (Group) request.getAttribute("group");
%>
<!DOCTYPE html>
<html lang="en">
<head>
    <link rel="stylesheet" href="css/style.css">
    <meta charset="UTF-8">
    <title>Edit Group</title>
</head>
<body>
<h1>Edit Group</h1>

<form method="post" action="edit-group">
    <input type="hidden" name="id" value="<%= group.getId() %>">

    <label>Speciality:
        <select name="idSpeciality">
            <c:forEach var="s" items="${specialities}">
                <c:set var="selected" value="${group.idSpeciality == s.id ? 'selected' : ''}" />
                <option value="${s.id}" ${selected}>${s.nameSpeciality}</option>
            </c:forEach>
        </select>
    </label><br>

    <label>Qualification:
        <select name="idQualification">
            <c:forEach var="q" items="${qualifications}">
                <c:set var="selected" value="${group.idQualification == q.id ? 'selected' : ''}" />
                <option value="${q.id}" ${selected}>${q.nameQualification}</option>
            </c:forEach>
        </select>
    </label><br>

    <label>Form of Education:
        <select name="idFormEducation">
            <c:forEach var="f" items="${formeducations}">
                <c:set var="selected" value="${group.idFormEducation == f.id ? 'selected' : ''}" />
                <option value="${f.id}" ${selected}>${f.nameForm}</option>
            </c:forEach>
        </select>
    </label><br>

    <label>Faculty:
        <input type="text" name="faculty" value="<%= group.getFaculty() %>" required>
    </label><br>

    <label>Name:
        <input type="text" name="name" value="<%= group.getName() %>" required>
    </label><br>

    <label>Course:
        <input type="number" name="course" value="<%= group.getCourse() %>" required>
    </label><br>

    <label>Student Count:
        <input type="number" name="countStudent" value="<%= group.getCountStudent() %>" required>
    </label><br>

    <label>Subgroup Count:
        <input type="number" name="countSubgroup" value="<%= group.getCountSubgroup() %>" required>
    </label><br>

    <button type="submit">Update Group</button>
</form>

<p><a href="groups">← Back to Groups</a></p>
</body>
</html>

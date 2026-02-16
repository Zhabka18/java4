<%@ page contentType="text/html;charset=UTF-8" language="java" pageEncoding="UTF-8" %>
<%@ page import="com.example.studentgroups.model.*" %>
<%@ page import="java.util.*" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Add Group</title>
    <link rel="stylesheet" href="css/style.css">
</head>
<body>

<h1>Add New Group</h1>

<form method="post" action="groups">
    <label>Speciality:
        <select name="idSpeciality">
            <%
                List<Speciality> specialities = (List<Speciality>) request.getAttribute("specialities");
                for (Speciality s : specialities) {
            %>
                <option value="<%= s.getId() %>"><%= s.getNameSpeciality() %></option>
            <% } %>
        </select>
    </label><br>

    <label>Qualification:
        <select name="idQualification">
            <%
                List<Qualification> qualifications = (List<Qualification>) request.getAttribute("qualifications");
                for (Qualification q : qualifications) {
            %>
                <option value="<%= q.getId() %>"><%= q.getNameQualification() %></option>
            <% } %>
        </select>
    </label><br>

    <label>Form of Education:
        <select name="idFormEducation">
            <%
                List<FormEducation> forms = (List<FormEducation>) request.getAttribute("formeducations");
                for (FormEducation f : forms) {
            %>
                <option value="<%= f.getId() %>"><%= f.getNameForm() %></option>
            <% } %>
        </select>
    </label><br>

    <label>Faculty: <input type="text" name="faculty" required></label><br>
    <label>Name: <input type="text" name="name" required></label><br>
    <label>Course: <input type="number" name="course" required></label><br>
    <label>Student Count: <input type="number" name="countStudent" required></label><br>
    <label>Subgroup Count: <input type="number" name="countSubgroup" required></label><br>
    <button type="submit">Add Group</button>
</form>

<p><a href="groups">Back to Group List</a></p>

</body>
</html>

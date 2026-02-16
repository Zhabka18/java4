<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Add Speciality</title>
    <link rel="stylesheet" href="css/style.css">
</head>
<body>

<h1>Add New Speciality</h1>

<form method="post" action="specialities">
    <input type="hidden" name="action" value="add">

    <label>Name:
        <input type="text" name="nameSpeciality" required>
    </label><br>

    <label>Profile:
        <input type="text" name="profile" required>
    </label><br>

    <button type="submit">Save</button>
</form>

<p><a href="specialities">← Back to List</a></p>

</body>
</html>

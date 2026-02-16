<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Add Qualification</title>
    <link rel="stylesheet" href="css/style.css">
</head>
<body>

<h1>Add New Qualification</h1>

<form method="post" action="qualifications">
    <input type="hidden" name="action" value="add">
    <label>Name: <input type="text" name="name" required></label><br>
    <button type="submit">Add</button>
</form>


<p><a href="qualifications">← Back to Qualifications</a></p>

</body>
</html>

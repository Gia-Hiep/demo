<%@ page contentType="text/html; charset=UTF-8" %>
<html>
<head>
    <title>Add Student</title>
</head>
<body>
<h2>Add Student</h2>

<form action="${pageContext.request.contextPath}/students/save" method="post">
    ID: <input type="text" name="id"/><br/>
    Name: <input type="text" name="name"/><br/>
    Email: <input type="text" name="email"/><br/>
    Score: <input type="text" name="score"/><br/>
    <button type="submit">Save</button>
</form>

<p>
    <a href="${pageContext.request.contextPath}/students">Back to list</a>
</p>

</body>
</html>

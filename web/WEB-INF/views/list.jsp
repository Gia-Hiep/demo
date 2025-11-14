<%@ page contentType="text/html; charset=UTF-8" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<html>
<head>
    <title>Student List</title>
</head>
<body>
<h2>Student List</h2>

<c:if test="${not empty message}">
    <p style="color: green">${message}</p>
</c:if>

<table border="1" cellpadding="5">
    <tr>
        <th>ID</th>
        <th>Name</th>
        <th>Email</th>
        <th>Score</th>
    </tr>
    <c:forEach var="s" items="${students}">
        <tr>
            <td>${s.id}</td>
            <td>${s.name}</td>
            <td>${s.email}</td>
            <td>${s.score}</td>
        </tr>
    </c:forEach>
</table>

<p>
    <a href="${pageContext.request.contextPath}/students/new">Add New Student</a>
</p>

<form action="${pageContext.request.contextPath}/students/save-to-file" method="post">
    <button type="submit">Save all to TXT file</button>
</form>

<form action="${pageContext.request.contextPath}/students/load-from-file" method="post">
    <button type="submit">Load from TXT to DB</button>
</form>

</body>
</html>

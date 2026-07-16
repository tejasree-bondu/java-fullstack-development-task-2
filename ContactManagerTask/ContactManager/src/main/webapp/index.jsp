<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Contact Manager</title>
    <link rel="stylesheet" href="css/style.css">
</head>
<body>
<div class="container">
    <h1>Contact Manager</h1>
    <p>Welcome to the Contact Management System</p>
    <a href="${pageContext.request.contextPath}/contacts">
        View Contacts
    </a>
    <a href="${pageContext.request.contextPath}/contacts/add">
        Add Contact
    </a>
</div>
</body>
</html>
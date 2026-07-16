<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Contact List</title>
    <link rel="stylesheet" href="css/style.css">
</head>
<body>
<div class="container">
    <h2>Contact List</h2>
    <a href="${pageContext.request.contextPath}/contacts/add">
        Add New Contact
    </a>
    <br><br>
    <c:choose>
        <c:when test="${empty contacts}">
            <h3>No Contacts Available</h3>
        </c:when>
        <c:otherwise>
            <table>
                <tr>
                    <th>ID</th>
                    <th>Name</th>
                    <th>Email</th>
                    <th>Phone</th>
                </tr>
                <c:forEach var="contact" items="${contacts}">
                    <tr>
                        <td>
                            <c:out value="${contact.id}"/>
                        </td>
                        <td>
                            <c:out value="${contact.name}"/>
                        </td>
                        <td>
                            <c:out value="${contact.email}"/>
                        </td>
                        <td>
                            <c:out value="${contact.phone}"/>
                        </td>
                    </tr>
                </c:forEach>
            </table>
        </c:otherwise>
    </c:choose>
</div>
</body>
</html>
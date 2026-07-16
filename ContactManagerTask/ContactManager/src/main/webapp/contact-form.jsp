<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html>
<head>
    <title>Add Contact</title>
    <link rel="stylesheet" href="css/style.css">
</head>
<body>
<div class="container">
    <h2>Add Contact</h2>
    <form action="${pageContext.request.contextPath}/contacts/add" method="post">
        <label>Name</label>
        <input type="text"
               name="name"
               value="${name}">
        <span class="error">
            ${nameError}
        </span>
        <br><br>
        <label>Email</label>
        <input type="email"
               name="email"
               value="${email}">
        <span class="error">
            ${emailError}
        </span>
        <br><br>
        <label>Phone</label>
        <input type="text"
               name="phone"
               value="${phone}">

        <span class="error">
            ${phoneError}
        </span>
        <br><br>
        <button type="submit">
            Save Contact
        </button>
    </form>
</div>
</body>
</html>
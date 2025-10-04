<%@ page contentType="text/html; charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Registration</title>
</head>
<body>
    <h1>Registration</h1>
    <form action="register" method="post">
        <div class="info">
    <p>
        <label for="email">Email:</label>
        <input type="email" name="email" id="email" required>
    </p>
    <p>
        <label for="firstName">First name:</label>
        <input type="text" name="firstName" id="firstName">
    </p>
    <p>
        <label for="lastName">Last name:</label>
        <input type="text" name="lastName" id="lastName">
    </p>
    <p>
        <label for="heardFrom">Heard from:</label>
        <select name="heardFrom" id="heardFrom">
            <option value="search">Search Engine</option>
            <option value="friend">Friend</option>
            <option value="other">Other</option>
        </select>
    </p>
    <p>
        <label>Updates:</label>
        <input type="checkbox" name="updates" value="true"> Yes, send me updates
    </p>
    <p>
        <label>Contact via:</label>
        <input type="radio" name="contactVia" value="email" checked> Email
        <input type="radio" name="contactVia" value="phone"> Phone
    </p>
</div>
    </form>

    <p><a href="index.jsp">Home</a></p>
</body>
</html>

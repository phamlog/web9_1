<%@ page contentType="text/html; charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Cookies</title>
</head>
<body>
    <h1>Cookies</h1>
    <table border="1" cellpadding="5">
        <tr><th>Name</th><th>Value</th></tr>
        <c:forEach var="cookieItem" items="${cookie}">
            <tr>
                <td><c:out value="${cookieItem.key}" /></td>
                <td><c:out value="${cookieItem.value.value}" /></td>
            </tr>
        </c:forEach>
    </table>
    <p><a href="index.jsp">Home</a></p>
</body>
</html>

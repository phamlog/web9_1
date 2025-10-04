<%@ page contentType="text/html; charset=UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>CD list</title>
    <link rel="stylesheet" href="styles/main.css" type="text/css"/>
</head>
<body>
<h1>CD list</h1>

<table border="1" cellspacing="0" cellpadding="5">
    <tr>
        <th>Description</th>
        <th class="right">Price</th>
        <th>&nbsp;</th>
    </tr>
    <c:forEach var="p" items="${sessionScope.products}">
        <tr>
            <td><c:out value="${p.description}"/></td>
            <td class="right"><c:out value="${p.priceCurrencyFormat}"/></td>
            <td>
                <form action="cart" method="post">
                    <input type="hidden" name="action" value="cart"/>
                    <input type="hidden" name="productCode" value="<c:out value='${p.code}'/>"/>
                    <input type="hidden" name="quantity" value="1"/>
                    <input type="button" value="Add To Cart" onclick="this.form.submit()"/>
                </form>
            </td>
        </tr>
    </c:forEach>
</table>
</body>
</html>

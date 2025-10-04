<%@ page contentType="text/html; charset=UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
	<meta charset="UTF-8">
    <title>Your cart</title>
    <link rel="stylesheet" href="styles/main.css" type="text/css"/>
</head>
<body>
<h1>Your cart</h1>

<table border="1" cellspacing="0" cellpadding="5">
    <tr>
        <th>Quantity</th>
        <th>Description</th>
        <th>Price</th>
        <th>Amount</th>
        <th></th>
    </tr>
    <c:forEach var="item" items="${sessionScope.cart.items}">
        <tr>
            <td>
                <form action="cart" method="post">
                    <input type="hidden" name="action" value="cart"/>
                    <input type="hidden" name="productCode" value="<c:out value='${item.product.code}'/>"/>
                    <input type="text" name="quantity" value="<c:out value='${item.quantity}'/>" size="2"/>
                    <input type="button" value="Update" onclick="this.form.submit()"/>
                </form>
            </td>
            <td><c:out value="${item.product.description}"/></td>
            <td><c:out value="${item.product.priceCurrencyFormat}"/></td>
            <td><c:out value="${item.totalCurrencyFormat}"/></td>
            <td>
                <form action="cart" method="post">
                    <input type="hidden" name="action" value="cart"/>
                    <input type="hidden" name="productCode" value="<c:out value='${item.product.code}'/>"/>
                    <input type="hidden" name="quantity" value="0"/>
                    <input type="button" value="Remove Item" onclick="this.form.submit()"/>
                </form>
            </td>
        </tr>
    </c:forEach>
</table>

<p><b>To change the quantity</b>, enter the new quantity and click on the Update button.</p>

<form action="cart" method="post">
    <input type="hidden" name="action" value="shop"/>
    <input type="submit" value="Continue Shopping"/>
</form>

<form action="cart" method="post">
    <input type="hidden" name="action" value="checkout"/>
    <input type="submit" value="Checkout"/>
</form>
</body>
</html>

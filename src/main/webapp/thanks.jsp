<%@ page contentType="text/html;charset=UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core"%>
<%@ include file="/includes/header.html"%>

<div class="page">
	<div class="form-container">
		<img src="images/murach_icon.jpg" alt="Logo">
		<h1>Thanks for joining our email list</h1>
		<p>Here is the information that you entered:</p>

		<!-- B8-1: chỉ định scope rõ ràng -->
		<div class="info">
			<p>
				<label>Email:</label><span>${requestScope.user.email}</span>
			</p>
			<p>
				<label>First Name:</label><span>${requestScope.user.firstName}</span>
			</p>
			<p>
				<label>Last Name:</label><span>${requestScope.user.lastName}</span>
			</p>
		</div>

		<hr />

		<h3>More info</h3>
		<p>
			<label>Current Date:</label><span>${requestScope.currentDate}</span>
		</p>

		<c:if test="${not empty sessionScope.users}">
			<p>
				<strong>First two users in session list:</strong>
			</p>
			<div class="info">
				<c:forEach var="u" items="${sessionScope.users}" begin="0" end="1">
					<p>
						<label>User:</label> <span>${u.firstName} ${u.lastName}
							&lt;${u.email}&gt;</span>
					</p>
				</c:forEach>
			</div>
		</c:if>

		<p>
			<label>Customer Service:</label> <span>${applicationScope.custServEmail}</span>
		</p>

		<form action="index.jsp" method="get">
			<input type="submit" value="Return">
		</form>
	</div>
</div>

<%@ include file="/includes/footer.jsp"%>

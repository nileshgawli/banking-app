<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
	pageEncoding="ISO-8859-1"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt"%>
<!DOCTYPE html>
<html>
<head>
<title>Customer Dashboard</title>
<script src="https://cdn.tailwindcss.com"></script>
</head>
<body class="bg-gray-100">
	<div class="container mx-auto mt-10 p-5">
		<div class="flex justify-between items-center mb-6">
			<h1 class="text-3xl font-bold text-gray-800">Welcome,
				${sessionScope.user.firstName}!</h1>
			<a href="${pageContext.request.contextPath}/logout"
				class="bg-red-500 hover:bg-red-700 text-white font-bold py-2 px-4 rounded">Logout</a>
		</div>

		<c:if test="${not empty param.success}">
			<div
				class="bg-green-100 border border-green-400 text-green-700 px-4 py-3 rounded relative mb-4"
				role="alert">
				<span class="block sm:inline">${param.success}</span>
			</div>
		</c:if>

		<!-- Account Summary -->
		<div class="bg-white p-6 rounded-lg shadow-md mb-8">
			<h2 class="text-xl font-semibold mb-4">Account Summary</h2>
			<div class="grid grid-cols-2 gap-4">
				<div>
					<p class="text-gray-600">Account Number</p>
					<p class="text-2xl font-bold">${account.accountNumber}</p>
				</div>
				<div class="text-right">
					<p class="text-gray-600">Current Balance</p>
					<p class="text-2xl font-bold text-green-600">
						&#8377;
						<fmt:formatNumber value="${account.balance}" type="number" />
					</p>
				</div>
			</div>
		</div>

		<!-- Quick Actions -->
		<div class="grid grid-cols-1 md:grid-cols-3 gap-6">
			<a
				href="${pageContext.request.contextPath}/customer?action=newTransaction"
				class="block bg-white p-6 rounded-lg shadow-md hover:shadow-xl transition-shadow">
				<h2 class="text-xl font-semibold mb-4">New Transaction</h2>
				<p class="text-gray-600">Send money to another account.</p>
			</a> <a
				href="${pageContext.request.contextPath}/customer?action=passbook"
				class="block bg-white p-6 rounded-lg shadow-md hover:shadow-xl transition-shadow">
				<h2 class="text-xl font-semibold mb-4">View Passbook</h2>
				<p class="text-gray-600">Check your transaction history.</p>
			</a> <a
				href="${pageContext.request.contextPath}/customer?action=editProfile"
				class="block bg-white p-6 rounded-lg shadow-md hover:shadow-xl transition-shadow">
				<h2 class="text-xl font-semibold mb-4">Edit Profile</h2>
				<p class="text-gray-600">Update your personal information.</p>
			</a>
		</div>
	</div>
</body>
</html>
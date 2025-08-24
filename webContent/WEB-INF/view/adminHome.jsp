<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
	pageEncoding="ISO-8859-1"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<!DOCTYPE html>
<html>
<head>
<title>Admin Dashboard</title>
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
		<div class="grid grid-cols-1 md:grid-cols-3 gap-6">
			<a
				href="${pageContext.request.contextPath}/admin?action=manageCustomers"
				class="block bg-white p-6 rounded-lg shadow-md hover:shadow-xl transition-shadow">
				<h2 class="text-xl font-semibold mb-4">Customer Management</h2>
				<p class="text-gray-600">View, add, or suspend customer
					accounts.</p>
			</a> <a
				href="${pageContext.request.contextPath}/admin?action=addCustomerForm"
				class="block bg-white p-6 rounded-lg shadow-md hover:shadow-xl transition-shadow">
				<h2 class="text-xl font-semibold mb-4">Add New Customer</h2>
				<p class="text-gray-600">Create a new customer profile and
					account.</p>
			</a> <a
				href="${pageContext.request.contextPath}/admin?action=viewTransactions"
				class="block bg-white p-6 rounded-lg shadow-md hover:shadow-xl transition-shadow">
				<h2 class="text-xl font-semibold mb-4">Transaction Overview</h2>
				<p class="text-gray-600">View a complete log of all
					transactions.</p>
			</a>
		</div>
	</div>
</body>
</html>
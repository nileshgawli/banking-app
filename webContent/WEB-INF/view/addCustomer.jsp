<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
	pageEncoding="ISO-8859-1"%>
<!DOCTYPE html>
<html>
<head>
<title>Add New Customer</title>
<script src="https://cdn.tailwindcss.com"></script>
</head>
<body class="bg-gray-100 p-8">
	<div
		class="container mx-auto max-w-lg bg-white p-6 rounded-lg shadow-md">
		<div class="flex justify-between items-center mb-6">
			<h1 class="text-2xl font-bold">Add New Customer</h1>
			<a
				href="${pageContext.request.contextPath}/admin?action=manageCustomers"
				class="text-indigo-600 hover:underline">&larr; Back to Customers</a>
		</div>
		<form action="${pageContext.request.contextPath}/admin" method="post">
			<input type="hidden" name="action" value="addCustomer">
			<div class="mb-4">
				<label for="firstName"
					class="block text-gray-700 text-sm font-bold mb-2">First
					Name</label> <input type="text" id="firstName" name="firstName" required
					class="shadow appearance-none border rounded w-full py-2 px-3 text-gray-700">
			</div>
			<div class="mb-4">
				<label for="lastName"
					class="block text-gray-700 text-sm font-bold mb-2">Last
					Name</label> <input type="text" id="lastName" name="lastName" required
					class="shadow appearance-none border rounded w-full py-2 px-3 text-gray-700">
			</div>
			<div class="mb-4">
				<label for="email"
					class="block text-gray-700 text-sm font-bold mb-2">Email</label> <input
					type="email" id="email" name="email" required
					class="shadow appearance-none border rounded w-full py-2 px-3 text-gray-700">
			</div>
			<div class="mb-6">
				<label for="password"
					class="block text-gray-700 text-sm font-bold mb-2">Temporary
					Password</label> <input type="password" id="password" name="password"
					required
					class="shadow appearance-none border rounded w-full py-2 px-3 text-gray-700">
			</div>
			<button type="submit"
				class="w-full bg-indigo-500 hover:bg-indigo-700 text-white font-bold py-2 px-4 rounded">Create
				Customer</button>
		</form>
	</div>
</body>
</html>
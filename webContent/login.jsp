<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
	pageEncoding="ISO-8859-1"%>
<!DOCTYPE html>
<html lang="en">
<head>
<meta charset="UTF-8">
<title>Bank Login</title>
<script src="https://cdn.tailwindcss.com"></script>
</head>
<body class="bg-gray-100 flex items-center justify-center h-screen">
	<div class="w-full max-w-md bg-white p-8 rounded-lg shadow-md">
		<h2 class="text-2xl font-bold mb-6 text-center text-gray-800">Banking
			Application Login</h2>

		<c:if test="${not empty errorMessage}">
			<div
				class="bg-red-100 border border-red-400 text-red-700 px-4 py-3 rounded relative mb-4"
				role="alert">
				<span class="block sm:inline">${errorMessage}</span>
			</div>
		</c:if>

		<form action="login" method="post">
			<div class="mb-4">
				<label for="email"
					class="block text-gray-700 text-sm font-bold mb-2">Email
					(Username)</label> <input type="email" id="email" name="email" required
					class="shadow appearance-none border rounded w-full py-2 px-3 text-gray-700 leading-tight focus:outline-none focus:shadow-outline">
			</div>
			<div class="mb-4">
				<label for="password"
					class="block text-gray-700 text-sm font-bold mb-2">Password</label>
				<input type="password" id="password" name="password" required
					class="shadow appearance-none border rounded w-full py-2 px-3 text-gray-700 mb-3 leading-tight focus:outline-none focus:shadow-outline">
			</div>
			<div class="mb-6">
				<label for="role" class="block text-gray-700 text-sm font-bold mb-2">Role</label>
				<select id="role" name="role"
					class="shadow appearance-none border rounded w-full py-2 px-3 text-gray-700 leading-tight focus:outline-none focus:shadow-outline">
					<option value="customer">Customer</option>
					<option value="admin">Admin</option>
				</select>
			</div>
			<div class="flex items-center justify-between">
				<button type="submit"
					class="bg-indigo-500 hover:bg-indigo-700 text-white font-bold py-2 px-4 rounded focus:outline-none focus:shadow-outline w-full">
					Sign In</button>
			</div>
		</form>
	</div>
</body>
</html>
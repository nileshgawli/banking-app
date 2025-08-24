<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
	pageEncoding="ISO-8859-1"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<!DOCTYPE html>
<html>
<head>
<title>Change Password</title>
<script src="https://cdn.tailwindcss.com"></script>
</head>
<body class="bg-gray-100 flex items-center justify-center h-screen">
	<div
		class="container mx-auto max-w-lg bg-white p-6 rounded-lg shadow-md">
		<h1 class="text-2xl font-bold mb-2">Set Your New Password</h1>
		<p class="text-gray-600 mb-6">For security, you must change the
			temporary password provided by the admin.</p>

		<c:if test="${not empty errorMessage}">
			<div
				class="bg-red-100 border border-red-400 text-red-700 px-4 py-3 rounded relative mb-4"
				role="alert">
				<span>${errorMessage}</span>
			</div>
		</c:if>

		<form action="${pageContext.request.contextPath}/customer"
			method="post">
			<input type="hidden" name="action" value="changePassword">
			<div class="mb-4">
				<label for="newPassword"
					class="block text-gray-700 text-sm font-bold mb-2">New
					Password</label> <input type="password" id="newPassword" name="newPassword"
					required
					class="shadow appearance-none border rounded w-full py-2 px-3 text-gray-700">
			</div>
			<div class="mb-6">
				<label for="confirmPassword"
					class="block text-gray-700 text-sm font-bold mb-2">Confirm
					New Password</label> <input type="password" id="confirmPassword"
					name="confirmPassword" required
					class="shadow appearance-none border rounded w-full py-2 px-3 text-gray-700">
			</div>
			<button type="submit"
				class="w-full bg-indigo-500 hover:bg-indigo-700 text-white font-bold py-2 px-4 rounded">Set
				Password</button>
		</form>
	</div>
</body>
</html>
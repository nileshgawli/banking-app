<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
	pageEncoding="ISO-8859-1"%>
<!DOCTYPE html>
<html>
<head>
<title>Edit Profile</title>
<script src="https://cdn.tailwindcss.com"></script>
</head>
<body class="bg-gray-100 p-8">
	<div
		class="container mx-auto max-w-lg bg-white p-6 rounded-lg shadow-md">
		<div class="flex justify-between items-center mb-6">
			<h1 class="text-2xl font-bold">Edit Profile</h1>
			<a
				href="${pageContext.request.contextPath}/customer?action=dashboard"
				class="text-indigo-600 hover:underline">&larr; Back to Dashboard</a>
		</div>
		<form action="${pageContext.request.contextPath}/customer"
			method="post">
			<input type="hidden" name="action" value="updateProfile">
			<div class="mb-4">
				<label for="firstName"
					class="block text-gray-700 text-sm font-bold mb-2">First
					Name</label> <input type="text" id="firstName" name="firstName"
					value="${sessionScope.user.firstName}" required
					class="shadow appearance-none border rounded w-full py-2 px-3 text-gray-700">
			</div>
			<div class="mb-4">
				<label for="lastName"
					class="block text-gray-700 text-sm font-bold mb-2">Last
					Name</label> <input type="text" id="lastName" name="lastName"
					value="${sessionScope.user.lastName}" required
					class="shadow appearance-none border rounded w-full py-2 px-3 text-gray-700">
			</div>
			<div class="mb-6">
				<label for="email"
					class="block text-gray-700 text-sm font-bold mb-2">Email</label> <input
					type="email" id="email" name="email"
					value="${sessionScope.user.email}" required
					class="shadow appearance-none border rounded w-full py-2 px-3 text-gray-700">
			</div>
			<button type="submit"
				class="w-full bg-indigo-500 hover:bg-indigo-700 text-white font-bold py-2 px-4 rounded">Update
				Profile</button>
		</form>
	</div>

	<div class="mt-2 max-w-lg bg-white p-6 rounded-lg shadow-md">
		<h1 class="text-2xl font-bold mb-6">Change Password</h1>

		<c:if test="${not empty passwordSuccessMessage}">
			<div
				class="bg-green-100 border border-green-400 text-green-700 px-4 py-3 rounded mb-4">${passwordSuccessMessage}</div>
		</c:if>
		<c:if test="${not empty passwordErrorMessage}">
			<div
				class="bg-red-100 border border-red-400 text-red-700 px-4 py-3 rounded mb-4">${passwordErrorMessage}</div>
		</c:if>

		<form action="${pageContext.request.contextPath}/customer"
			method="post">
			<input type="hidden" name="action" value="updatePassword">
			<div class="mb-4">
				<label for="oldPassword"
					class="block text-gray-700 text-sm font-bold mb-2">Old
					Password</label> <input type="password" id="oldPassword" name="oldPassword"
					required
					class="shadow appearance-none border rounded w-full py-2 px-3 text-gray-700">
			</div>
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
				class="w-full bg-gray-700 hover:bg-black text-white font-bold py-2 px-4 rounded">Change
				Password</button>
		</form>
	</div>

</body>
</html>
<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
	pageEncoding="ISO-8859-1"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt"%>
<!DOCTYPE html>
<html>
<head>
<title>Manage Customers</title>
<script src="https://cdn.tailwindcss.com"></script>
</head>
<body class="bg-gray-100 p-8">
	<div class="container mx-auto bg-white p-6 rounded-lg shadow-md">
		<div class="flex justify-between items-center mb-6">
			<h1 class="text-2xl font-bold">Manage Customers</h1>
			<a href="${pageContext.request.contextPath}/admin?action=dashboard"
				class="text-indigo-600 hover:underline"> &larr; Back to
				Dashboard</a>
		</div>
		<div class="overflow-x-auto">
			<table class="min-w-full bg-white">
				<thead class="bg-gray-800 text-white">
					<tr>
						<th class="py-3 px-4 uppercase font-semibold text-sm text-left">Customer
							ID</th>
						<th class="py-3 px-4 uppercase font-semibold text-sm text-left">Name</th>
						<th class="py-3 px-4 uppercase font-semibold text-sm text-left">Email</th>
						<th class="py-3 px-4 uppercase font-semibold text-sm text-left">Account
							Number</th>
						<th class="py-3 px-4 uppercase font-semibold text-sm text-left">Balance</th>
						<th class="py-3 px-4 uppercase font-semibold text-sm text-left">Status</th>
						<th class="py-3 px-4 uppercase font-semibold text-sm text-center">Actions</th>
					</tr>
				</thead>
				<tbody class="text-gray-700">
					<c:forEach var="customer" items="${customers}">
						<tr class="border-b">
							<td class="py-3 px-4">${customer.userId}</td>
							<td class="py-3 px-4">${customer.firstName}
								${customer.lastName}</td>
							<td class="py-3 px-4">${customer.email}</td>
							<td class="py-3 px-4">${customerAccounts[customer.userId].accountNumber}</td>
							<td class="py-3 px-4">&#8377;<fmt:formatNumber
									value="${customerAccounts[customer.userId].balance}"
									type="number" />
							</td>
							<td class="py-3 px-4"><span
								class="px-2 py-1 font-semibold leading-tight rounded-full ${customerAccounts[customer.userId].status == 'active' ? 'text-green-700 bg-green-100' : 'text-red-700 bg-red-100'}">
									${customerAccounts[customer.userId].status} </span></td>
							<td class="py-3 px-4 text-center"><c:set var="account"
									value="${customerAccounts[customer.userId]}" /> <c:url
									var="toggleUrl" value="/admin">
									<c:param name="action" value="toggleStatus" />
									<c:param name="accountNumber" value="${account.accountNumber}" />
								</c:url> <c:choose>
									<c:when test="${account.status == 'active'}">
										<a href="${toggleUrl}"
											class="bg-red-500 hover:bg-red-700 text-white font-bold py-1 px-3 rounded text-xs">Suspend</a>
									</c:when>
									<c:otherwise>
										<a href="${toggleUrl}"
											class="bg-green-500 hover:bg-green-700 text-white font-bold py-1 px-3 rounded text-xs">Reactivate</a>
									</c:otherwise>
								</c:choose></td>
						</tr>
					</c:forEach>
				</tbody>
			</table>
		</div>
	</div>
</body>
</html>
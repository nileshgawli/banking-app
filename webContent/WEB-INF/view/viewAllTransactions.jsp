<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
	pageEncoding="ISO-8859-1"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt"%>
<!DOCTYPE html>
<html>
<head>
<title>All Transactions</title>
<script src="https://cdn.tailwindcss.com"></script>
</head>
<body class="bg-gray-100 p-8">
	<div class="container mx-auto bg-white p-6 rounded-lg shadow-md">
		<div class="flex justify-between items-center mb-6">
			<h1 class="text-2xl font-bold">All System Transactions</h1>
			<a href="${pageContext.request.contextPath}/admin?action=dashboard"
				class="text-indigo-600 hover:underline">&larr; Back to Dashboard</a>
		</div>
		<div class="overflow-x-auto">
			<table class="min-w-full bg-white">
				<thead class="bg-gray-800 text-white">
					<tr>
						<th class="py-3 px-4 uppercase font-semibold text-sm text-left">Transaction
							ID</th>
						<th class="py-3 px-4 uppercase font-semibold text-sm text-left">Date</th>
						<th class="py-3 px-4 uppercase font-semibold text-sm text-left">Sender
							Account</th>
						<th class="py-3 px-4 uppercase font-semibold text-sm text-left">Receiver
							Account</th>
						<th class="py-3 px-4 uppercase font-semibold text-sm text-left">Amount</th>
						<th class="py-3 px-4 uppercase font-semibold text-sm text-left">Type</th>
					</tr>
				</thead>
				<tbody class="text-gray-700">
					<c:forEach var="tx" items="${transactions}">
						<tr class="border-b">
							<td class="py-3 px-4">${tx.transactionId}</td>
							<td class="py-3 px-4"><fmt:formatDate
									value="${tx.transactionDate}" pattern="yyyy-MM-dd HH:mm:ss" /></td>
							<td class="py-3 px-4">${tx.senderAccountNumber}</td>
							<td class="py-3 px-4">${tx.receiverAccountNumber}</td>
							<td class="py-3 px-4">&#8377;<fmt:formatNumber
									value="${tx.amount}" type="number" />
							</td>
							<td class="py-3 px-4">${tx.transactionType}</td>
						</tr>
					</c:forEach>
				</tbody>
			</table>
		</div>
	</div>
</body>
</html>
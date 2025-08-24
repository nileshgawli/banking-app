<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
	pageEncoding="ISO-8859-1"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt"%>
<!DOCTYPE html>
<html>
<head>
<title>Passbook</title>
<script src="https://cdn.tailwindcss.com"></script>
</head>
<body class="bg-gray-100 p-8">
	<div class="container mx-auto bg-white p-6 rounded-lg shadow-md">
		<div class="flex justify-between items-center mb-6">
			<h1 class="text-2xl font-bold">Transaction History for Account
				${account.accountNumber}</h1>
			<a
				href="${pageContext.request.contextPath}/customer?action=dashboard"
				class="text-indigo-600 hover:underline">&larr; Back to Dashboard</a>
		</div>
		<div class="overflow-x-auto">
			<table class="min-w-full bg-white">
				<thead class="bg-gray-800 text-white">
					<tr>
						<th class="py-3 px-4 uppercase font-semibold text-sm text-left">Date</th>
						<th class="py-3 px-4 uppercase font-semibold text-sm text-left">Description</th>
						<th class="py-3 px-4 uppercase font-semibold text-sm text-right">Debit</th>
						<th class="py-3 px-4 uppercase font-semibold text-sm text-right">Credit</th>
					</tr>
				</thead>
				<tbody class="text-gray-700">
					<c:forEach var="tx" items="${transactions}">
						<tr class="border-b">
							<td class="py-3 px-4"><fmt:formatDate
									value="${tx.transactionDate}" pattern="yyyy-MM-dd HH:mm:ss" /></td>
							<td class="py-3 px-4"><c:choose>
									<c:when
										test="${tx.transactionType == 'transfer' && tx.senderAccountNumber == account.accountNumber}">
                                        Transfer to Acc ${tx.receiverAccountNumber}
                                    </c:when>
									<c:when
										test="${tx.transactionType == 'transfer' && tx.receiverAccountNumber == account.accountNumber}">
                                        Transfer from Acc ${tx.senderAccountNumber}
                                    </c:when>
									<c:when test="${tx.transactionType == 'deposit'}">
                                        Cash Deposit
                                    </c:when>
									<c:when test="${tx.transactionType == 'withdraw'}">
                                        Cash Withdrawal
                                    </c:when>
								</c:choose></td>
							<td class="py-3 px-4 text-right"><c:if
									test="${tx.senderAccountNumber == account.accountNumber}">
									<span class="text-red-600">- &#8377;<fmt:formatNumber
											value="${tx.amount}" type="number" /></span>
								</c:if></td>

							<td class="py-3 px-4 text-right"><c:if
									test="${tx.receiverAccountNumber == account.accountNumber}">
									<span class="text-green-600">+ &#8377;<fmt:formatNumber
											value="${tx.amount}" type="number" /></span>
								</c:if></td>
						</tr>
					</c:forEach>
				</tbody>
			</table>
		</div>
	</div>
</body>
</html>
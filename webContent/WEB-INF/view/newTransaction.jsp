<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
	pageEncoding="ISO-8859-1"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html>
<head>
    <title>New Transaction</title>
    <script src="https://cdn.tailwindcss.com"></script>
</head>
<body class="bg-gray-100 p-8">
    <div class="container mx-auto max-w-lg bg-white p-6 rounded-lg shadow-md">
        <div class="flex justify-between items-center mb-6">
            <h1 class="text-2xl font-bold">New Transaction</h1>
            <a href="${pageContext.request.contextPath}/customer?action=dashboard" class="text-indigo-600 hover:underline">&larr; Back to Dashboard</a>
        </div>
        
        <c:if test="${not empty errorMessage}">
            <div class="bg-red-100 border border-red-400 text-red-700 px-4 py-3 rounded relative mb-4" role="alert">
                <span>${errorMessage}</span>
            </div>
        </c:if>

        <form action="${pageContext.request.contextPath}/customer" method="post">
            <input type="hidden" name="action" value="performTransaction">
            
            <div class="mb-4">
                <label for="transactionType" class="block text-gray-700 text-sm font-bold mb-2">Transaction Type</label>
                <select id="transactionType" name="transactionType" required class="shadow appearance-none border rounded w-full py-2 px-3 text-gray-700" onchange="toggleReceiverField()">
                    <option value="deposit">Deposit Money</option>
                    <option value="withdraw">Withdraw Money</option>
                    <option value="transfer">Send Money (Transfer)</option>
                </select>
            </div>
            
            <div id="receiverAccountField" class="mb-4 hidden">
                <label for="receiverAccount" class="block text-gray-700 text-sm font-bold mb-2">Receiver's Account Number</label>
                <input type="number" id="receiverAccount" name="receiverAccount" class="shadow appearance-none border rounded w-full py-2 px-3 text-gray-700">
            </div>

            <div class="mb-6">
                <label for="amount" class="block text-gray-700 text-sm font-bold mb-2">Amount (&#8377;)</label>
                <input type="number" step="0.01" id="amount" name="amount" required class="shadow appearance-none border rounded w-full py-2 px-3 text-gray-700">
            </div>
            
            <button type="submit" class="w-full bg-indigo-500 hover:bg-indigo-700 text-white font-bold py-2 px-4 rounded">Submit Transaction</button>
        </form>
    </div>

    <script>
        function toggleReceiverField() {
            var transactionType = document.getElementById('transactionType').value;
            var receiverField = document.getElementById('receiverAccountField');
            var receiverInput = document.getElementById('receiverAccount');

            if (transactionType === 'transfer') {
                receiverField.classList.remove('hidden');
                receiverInput.required = true;
            } else {
                receiverField.classList.add('hidden');
                receiverInput.required = false;
            }
        }
        // Run on page load to set initial state
        toggleReceiverField();
    </script>
</body>
</html>
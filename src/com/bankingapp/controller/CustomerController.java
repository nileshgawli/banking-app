package com.bankingapp.controller;

import java.io.IOException;
import java.math.BigDecimal;
import java.sql.SQLException;
import java.util.List;

import com.bankingapp.dao.AccountDao;
import com.bankingapp.dao.TransactionDao;
import com.bankingapp.model.Account;
import com.bankingapp.model.Transaction;
import com.bankingapp.model.User;
import com.bankingapp.service.TransactionService;
import com.bankingapp.service.UserService;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/customer")
public class CustomerController extends HttpServlet {
	private final AccountDao accountDao = new AccountDao();
	private final TransactionDao transactionDao = new TransactionDao();
	private final TransactionService transactionService = new TransactionService();
	private final UserService userService = new UserService();

	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		String action = request.getParameter("action");
		action = (action == null) ? "dashboard" : action;

		HttpSession session = request.getSession(false);
		User user = (User) session.getAttribute("user");

		try {
			Account account = accountDao.getAccountByUserId(user.getUserId());
			request.setAttribute("account", account);

			switch (action) {
			case "passbook":
				viewPassbook(request, response, account.getAccountNumber());
				break;
			case "newTransaction":
				request.getRequestDispatcher("/WEB-INF/view/newTransaction.jsp").forward(request, response);
				break;
			case "editProfile":
				request.getRequestDispatcher("/WEB-INF/view/editProfile.jsp").forward(request, response);
				break;
			case "changePasswordForm": // New case
				request.getRequestDispatcher("/WEB-INF/view/changePassword.jsp").forward(request, response);
				break;
			default:
				request.getRequestDispatcher("/WEB-INF/view/customerHome.jsp").forward(request, response);
				break;
			}
		} catch (SQLException e) {
			throw new ServletException(e);
		}
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		String action = request.getParameter("action");
		try {
			if ("performTransaction".equals(action))
				performTransaction(request, response);
			else if ("updateProfile".equals(action))
				updateProfile(request, response);
			else if ("updatePassword".equals(action)) { // <-- NEW BLOCK
				updatePassword(request, response);
			} else if ("changePassword".equals(action)) { // New case
				changePassword(request, response);
			}
		} catch (Exception e) {
			request.setAttribute("errorMessage", e.getMessage());
			request.getRequestDispatcher("/WEB-INF/view/newTransaction.jsp").forward(request, response);
		}
	}

	private void changePassword(HttpServletRequest request, HttpServletResponse response)
			throws SQLException, IOException, ServletException {
		HttpSession session = request.getSession(false);
		User user = (User) session.getAttribute("user");
		String newPassword = request.getParameter("newPassword");
		String confirmPassword = request.getParameter("confirmPassword");

		if (!newPassword.equals(confirmPassword)) {
			request.setAttribute("errorMessage", "Passwords do not match.");
			request.getRequestDispatcher("/WEB-INF/view/changePassword.jsp").forward(request, response);
			return;
		}

		userService.forceUserPasswordChange(user.getUserId(), newPassword);

		user.setStatus("active");
		session.setAttribute("user", user);

		response.sendRedirect(
				request.getContextPath() + "/customer?action=dashboard&success=Password changed successfully!");
	}

	private void viewPassbook(HttpServletRequest request, HttpServletResponse response, long accNum)
			throws SQLException, ServletException, IOException {
		List<Transaction> transactions = transactionDao.getTransactionsByAccountNumber(accNum);
		request.setAttribute("transactions", transactions);
		request.getRequestDispatcher("/WEB-INF/view/passbook.jsp").forward(request, response);
	}

	private void performTransaction(HttpServletRequest request, HttpServletResponse response) throws Exception {
		HttpSession session = request.getSession(false);
		User user = (User) session.getAttribute("user");
		Account currentAccount = accountDao.getAccountByUserId(user.getUserId());

		String transactionType = request.getParameter("transactionType");
		BigDecimal amount = new BigDecimal(request.getParameter("amount"));
		String successMessage = "Transaction successful!";

		switch (transactionType) {
		case "deposit":
			transactionService.deposit(currentAccount.getAccountNumber(), amount);
			successMessage = "Deposit of $" + amount + " successful!";
			break;
		case "withdraw":
			transactionService.withdraw(currentAccount.getAccountNumber(), amount);
			successMessage = "Withdrawal of $" + amount + " successful!";
			break;
		case "transfer":
			long receiverAccNum = Long.parseLong(request.getParameter("receiverAccount"));
			transactionService.transfer(currentAccount.getAccountNumber(), receiverAccNum, amount);
			successMessage = "Transfer of $" + amount + " to account " + receiverAccNum + " successful!";
			break;
		default:
			throw new Exception("Invalid transaction type.");
		}

		response.sendRedirect(request.getContextPath() + "/customer?action=dashboard&success=" + successMessage);
	}

	private void updateProfile(HttpServletRequest request, HttpServletResponse response)
			throws SQLException, IOException {
		HttpSession session = request.getSession(false);
		User user = (User) session.getAttribute("user");

		user.setFirstName(request.getParameter("firstName"));
		user.setLastName(request.getParameter("lastName"));
		user.setEmail(request.getParameter("email"));

		userService.updateProfile(user);
		session.setAttribute("user", user);
		response.sendRedirect(request.getContextPath() + "/customer?action=dashboard&success=Profile Updated!");
	}

	private void updatePassword(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		HttpSession session = request.getSession(false);
		User user = (User) session.getAttribute("user");

		String oldPassword = request.getParameter("oldPassword");
		String newPassword = request.getParameter("newPassword");
		String confirmPassword = request.getParameter("confirmPassword");
		String successMessage = null;
		String errorMessage = null;

		if (!newPassword.equals(confirmPassword)) {
			errorMessage = "New passwords do not match.";
		} else {
			try {
				boolean isSuccess = userService.changeAuthenticatedUserPassword(user.getUserId(), oldPassword,
						newPassword);
				if (isSuccess) {
					successMessage = "Password updated successfully!";
				} else {
					errorMessage = "Incorrect old password.";
				}
			} catch (SQLException e) {
				errorMessage = "A database error occurred.";
				e.printStackTrace();
			}
		}

		request.setAttribute("passwordSuccessMessage", successMessage);
		request.setAttribute("passwordErrorMessage", errorMessage);
		request.getRequestDispatcher("/WEB-INF/view/editProfile.jsp").forward(request, response);
	}
}
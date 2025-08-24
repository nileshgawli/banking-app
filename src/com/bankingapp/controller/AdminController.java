package com.bankingapp.controller;

import java.io.IOException;
import java.sql.SQLException;
import java.util.List;
import java.util.Map;

import com.bankingapp.dao.TransactionDao;
import com.bankingapp.model.Account;
import com.bankingapp.model.Transaction;
import com.bankingapp.model.User;
import com.bankingapp.service.AccountService;
import com.bankingapp.service.UserService;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/admin")
public class AdminController extends HttpServlet {
	private final UserService userService = new UserService();
	private final AccountService accountService = new AccountService();
	private final TransactionDao transactionDao = new TransactionDao();

	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		String action = request.getParameter("action");
		action = (action == null) ? "dashboard" : action;

		try {
			switch (action) {
			case "manageCustomers":
				listCustomers(request, response);
				break;
			case "addCustomerForm":
				request.getRequestDispatcher("/WEB-INF/view/addCustomer.jsp").forward(request, response);
				break;
			case "viewTransactions":
				listAllTransactions(request, response);
				break;
			case "toggleStatus":
				toggleAccountStatus(request, response);
				break;
			default:
				request.getRequestDispatcher("/WEB-INF/view/adminHome.jsp").forward(request, response);
				break;
			}
		} catch (SQLException e) {
			throw new ServletException(e);
		}
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		String action = request.getParameter("action");
		if ("addCustomer".equals(action)) {
			try {
				addCustomer(request, response);
			} catch (SQLException e) {
				throw new ServletException(e);
			}
		}
	}

	private void listCustomers(HttpServletRequest request, HttpServletResponse response)
			throws SQLException, ServletException, IOException {
		List<User> customers = userService.listAllCustomers();
		Map<Integer, Account> customerAccounts = userService.getCustomerAccountsMap(customers);
		request.setAttribute("customers", customers);
		request.setAttribute("customerAccounts", customerAccounts);
		request.getRequestDispatcher("/WEB-INF/view/manageCustomers.jsp").forward(request, response);
	}

	private void addCustomer(HttpServletRequest request, HttpServletResponse response)
			throws SQLException, IOException {
		User newUser = new User();
		newUser.setFirstName(request.getParameter("firstName"));
		newUser.setLastName(request.getParameter("lastName"));
		newUser.setEmail(request.getParameter("email"));
		newUser.setPassword(request.getParameter("password"));
		userService.registerCustomer(newUser);
		response.sendRedirect(request.getContextPath() + "/admin?action=manageCustomers");
	}

	private void listAllTransactions(HttpServletRequest request, HttpServletResponse response)
			throws SQLException, ServletException, IOException {
		List<Transaction> transactions = transactionDao.getAllTransactions();
		request.setAttribute("transactions", transactions);
		request.getRequestDispatcher("/WEB-INF/view/viewAllTransactions.jsp").forward(request, response);
	}

	private void toggleAccountStatus(HttpServletRequest request, HttpServletResponse response)
			throws SQLException, IOException {
		long accountNumber = Long.parseLong(request.getParameter("accountNumber"));
		accountService.toggleAccountStatus(accountNumber);
		response.sendRedirect(request.getContextPath() + "/admin?action=manageCustomers");
	}
}
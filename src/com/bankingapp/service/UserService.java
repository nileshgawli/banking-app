package com.bankingapp.service;

import java.sql.SQLException;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import com.bankingapp.dao.AccountDao;
import com.bankingapp.dao.UserDao;
import com.bankingapp.model.Account;
import com.bankingapp.model.User;
import com.bankingapp.util.PasswordUtil;

public class UserService {
	private final UserDao userDao = new UserDao();
	private final AccountDao accountDao = new AccountDao();
	private final AccountService accountService = new AccountService();

	public void registerCustomer(User user) throws SQLException {
		user.setPassword(PasswordUtil.hashPassword(user.getPassword()));
		user.setRole("customer");
		user.setStatus("temporary_password"); // Set status for first login
		userDao.addUser(user);
		accountService.createNewAccount(user.getUserId());
	}

	public List<User> listAllCustomers() throws SQLException {
		return userDao.getAllUsersByRole("customer");
	}

	public Map<Integer, Account> getCustomerAccountsMap(List<User> customers) throws SQLException {
		return customers.stream().collect(Collectors.toMap(User::getUserId, user -> {
			try {
				return accountDao.getAccountByUserId(user.getUserId());
			} catch (SQLException e) {
				return null;
			}
		}));
	}

	public void updateProfile(User user) throws SQLException {
		userDao.updateUser(user);
	}

	public void forceUserPasswordChange(int userId, String newPassword) throws SQLException {
		String hashedPassword = PasswordUtil.hashPassword(newPassword);
		userDao.updatePassword(userId, hashedPassword);
	}

	public boolean changeAuthenticatedUserPassword(int userId, String oldPassword, String newPassword)
			throws SQLException {
		User user = userDao.getUserById(userId);
		// Check if the provided old password is correct
		if (user != null && PasswordUtil.checkPassword(oldPassword, user.getPassword())) {
			String hashedNewPassword = PasswordUtil.hashPassword(newPassword);
			userDao.updatePassword(userId, hashedNewPassword);
			return true; // Password changed successfully
		}
		return false; // Old password was incorrect
	}

}
package com.bankingapp.service;

import java.sql.SQLException;

import com.bankingapp.dao.UserDao;
import com.bankingapp.model.User;
import com.bankingapp.util.PasswordUtil;

public class AuthService {
	private final UserDao userDao = new UserDao();

	public User login(String email, String password, String role) throws SQLException {
		User user = userDao.getUserByEmail(email);
		if (user != null && user.getRole().equals(role) && PasswordUtil.checkPassword(password, user.getPassword())) {
			return user;
		}
		return null;
	}
}
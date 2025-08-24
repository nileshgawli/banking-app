package com.bankingapp.service;

import java.math.BigDecimal;
import java.sql.SQLException;
import java.util.concurrent.ThreadLocalRandom;

import com.bankingapp.dao.AccountDao;
import com.bankingapp.model.Account;

public class AccountService {
	private final AccountDao accountDao = new AccountDao();

	public void createNewAccount(int userId) throws SQLException {
		long accountNumber = generateUniqueAccountNumber();
		Account account = new Account();
		account.setAccountNumber(accountNumber);
		account.setUserId(userId);
		account.setBalance(BigDecimal.ZERO);
		account.setStatus("active");
		accountDao.createAccount(account);
	}

	public void toggleAccountStatus(long accountNumber) throws SQLException {
		Account account = accountDao.getAccountByAccountNumber(accountNumber);
		if (account != null) {
			String newStatus = "active".equals(account.getStatus()) ? "suspended" : "active";
			accountDao.updateAccountStatus(accountNumber, newStatus);
		}
	}

	private long generateUniqueAccountNumber() {
		return ThreadLocalRandom.current().nextLong(1000_0000_0000L, 10000_0000_0000L);
	}
}
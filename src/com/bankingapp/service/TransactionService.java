package com.bankingapp.service;

import java.math.BigDecimal;
import java.sql.Connection;

import com.bankingapp.dao.AccountDao;
import com.bankingapp.dao.TransactionDao;
import com.bankingapp.model.Account;
import com.bankingapp.model.Transaction;
import com.bankingapp.util.DatabaseUtil;

public class TransactionService {
	private final AccountDao accountDao = new AccountDao();
	private final TransactionDao transactionDao = new TransactionDao();

	public void deposit(long accountNumber, BigDecimal amount) throws Exception {
		if (amount.compareTo(BigDecimal.ZERO) <= 0) {
			throw new Exception("Deposit amount must be positive.");
		}
		performSingleAccountTransaction(accountNumber, amount, "deposit", true);
	}

	public void withdraw(long accountNumber, BigDecimal amount) throws Exception {
		if (amount.compareTo(BigDecimal.ZERO) <= 0) {
			throw new Exception("Withdrawal amount must be positive.");
		}
		performSingleAccountTransaction(accountNumber, amount, "withdraw", false);
	}

	private void performSingleAccountTransaction(long accountNumber, BigDecimal amount, String type, boolean isCredit)
			throws Exception {
		Connection conn = null;
		try {
			conn = DatabaseUtil.getConnection();
			conn.setAutoCommit(false);

			Account account = accountDao.getAccountByAccountNumber(accountNumber);
			if (account == null)
				throw new Exception("Account not found.");
			if (!"active".equals(account.getStatus()))
				throw new Exception("Account is not active.");

			BigDecimal newBalance;
			if (isCredit) {
				newBalance = account.getBalance().add(amount);
			} else {
				if (account.getBalance().compareTo(amount) < 0)
					throw new Exception("Insufficient funds for withdrawal.");
				newBalance = account.getBalance().subtract(amount);
			}

			accountDao.updateBalance(accountNumber, newBalance, conn);

			Transaction transaction = new Transaction();
			transaction.setAmount(amount);
			transaction.setTransactionType(type);

			if ("deposit".equals(type)) {
				transaction.setSenderAccountNumber(null); // From external source
				transaction.setReceiverAccountNumber(accountNumber);
			} else { // withdraw
				transaction.setSenderAccountNumber(accountNumber);
				transaction.setReceiverAccountNumber(null); // To external destination (cash)
			}

			transactionDao.createTransaction(transaction, conn);
			conn.commit();
		} catch (Exception e) {
			if (conn != null)
				conn.rollback();
			throw e;
		} finally {
			if (conn != null) {
				conn.setAutoCommit(true);
				conn.close();
			}
		}
	}

	public void transfer(long senderAccNum, long receiverAccNum, BigDecimal amount) throws Exception {
		if (senderAccNum == receiverAccNum) {
			throw new Exception("Sender and receiver accounts cannot be the same.");
		}
		if (amount.compareTo(BigDecimal.ZERO) <= 0) {
			throw new Exception("Transfer amount must be positive.");
		}

		Connection conn = null;
		try {
			conn = DatabaseUtil.getConnection();
			conn.setAutoCommit(false); // Begin transaction

			Account sender = accountDao.getAccountByAccountNumber(senderAccNum);
			Account receiver = accountDao.getAccountByAccountNumber(receiverAccNum);

			if (sender == null || receiver == null)
				throw new Exception("Invalid sender or receiver account number.");
			if (!"active".equals(sender.getStatus()) || !"active".equals(receiver.getStatus()))
				throw new Exception("One or both accounts are not active.");
			if (sender.getBalance().compareTo(amount) < 0)
				throw new Exception("Insufficient funds.");

			sender.setBalance(sender.getBalance().subtract(amount));
			accountDao.updateBalance(senderAccNum, sender.getBalance(), conn);

			receiver.setBalance(receiver.getBalance().add(amount));
			accountDao.updateBalance(receiverAccNum, receiver.getBalance(), conn);

			Transaction transaction = new Transaction();
			transaction.setSenderAccountNumber(senderAccNum);
			transaction.setReceiverAccountNumber(receiverAccNum);
			transaction.setAmount(amount);
			transaction.setTransactionType("transfer");
			transactionDao.createTransaction(transaction, conn);

			conn.commit(); // Commit transaction
		} catch (Exception e) {
			if (conn != null)
				conn.rollback();
			throw e;
		} finally {
			if (conn != null) {
				conn.setAutoCommit(true);
				conn.close();
			}
		}
	}
}
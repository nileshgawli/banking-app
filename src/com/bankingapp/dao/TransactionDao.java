package com.bankingapp.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import com.bankingapp.model.Transaction;
import com.bankingapp.util.DatabaseUtil;

public class TransactionDao {
	public void createTransaction(Transaction transaction, Connection conn) throws SQLException {
		String sql = "INSERT INTO transactions (sender_account_number, receiver_account_number, amount, transaction_type) VALUES (?, ?, ?, ?)";
		try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
			if (transaction.getSenderAccountNumber() != null) {
				pstmt.setLong(1, transaction.getSenderAccountNumber());
			} else {
				pstmt.setNull(1, java.sql.Types.BIGINT);
			}

			if (transaction.getReceiverAccountNumber() != null) {
				pstmt.setLong(2, transaction.getReceiverAccountNumber());
			} else {
				pstmt.setNull(2, java.sql.Types.BIGINT);
			}

			pstmt.setBigDecimal(3, transaction.getAmount());
			pstmt.setString(4, transaction.getTransactionType());
			pstmt.executeUpdate();
		}
	}

	public List<Transaction> getTransactionsByAccountNumber(long accountNumber) throws SQLException {
		List<Transaction> transactions = new ArrayList<>();
		String sql = "SELECT * FROM transactions WHERE sender_account_number = ? OR receiver_account_number = ? ORDER BY transaction_date DESC";
		try (Connection conn = DatabaseUtil.getConnection(); PreparedStatement pstmt = conn.prepareStatement(sql)) {
			pstmt.setLong(1, accountNumber);
			pstmt.setLong(2, accountNumber);
			try (ResultSet rs = pstmt.executeQuery()) {
				while (rs.next())
					transactions.add(extractTransactionFromResultSet(rs));
			}
		}
		return transactions;
	}

	public List<Transaction> getAllTransactions() throws SQLException {
		List<Transaction> transactions = new ArrayList<>();
		String sql = "SELECT * FROM transactions ORDER BY transaction_date DESC";
		try (Connection conn = DatabaseUtil.getConnection();
				Statement stmt = conn.createStatement();
				ResultSet rs = stmt.executeQuery(sql)) {
			while (rs.next())
				transactions.add(extractTransactionFromResultSet(rs));
		}
		return transactions;
	}

	private Transaction extractTransactionFromResultSet(ResultSet rs) throws SQLException {
		Transaction transaction = new Transaction();
		transaction.setTransactionId(rs.getInt("transaction_id"));
		transaction.setSenderAccountNumber((Long) rs.getObject("sender_account_number"));
		transaction.setReceiverAccountNumber((Long) rs.getObject("receiver_account_number"));
		transaction.setAmount(rs.getBigDecimal("amount"));
		transaction.setTransactionType(rs.getString("transaction_type"));
		transaction.setTransactionDate(rs.getTimestamp("transaction_date"));
		return transaction;
	}
}
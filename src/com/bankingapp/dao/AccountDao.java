package com.bankingapp.dao;

import com.bankingapp.model.Account;
import com.bankingapp.util.DatabaseUtil;
import java.math.BigDecimal;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class AccountDao {

	public void createAccount(Account account) throws SQLException {
		String sql = "INSERT INTO accounts (account_number, user_id, balance, status) VALUES (?, ?, ?, ?)";
		try (Connection conn = DatabaseUtil.getConnection(); PreparedStatement pstmt = conn.prepareStatement(sql)) {
			pstmt.setLong(1, account.getAccountNumber());
			pstmt.setInt(2, account.getUserId());
			pstmt.setBigDecimal(3, account.getBalance());
			pstmt.setString(4, account.getStatus());
			pstmt.executeUpdate();
		}
	}

	public Account getAccountByUserId(int userId) throws SQLException {
		String sql = "SELECT * FROM accounts WHERE user_id = ?";
		try (Connection conn = DatabaseUtil.getConnection(); PreparedStatement pstmt = conn.prepareStatement(sql)) {
			pstmt.setInt(1, userId);
			try (ResultSet rs = pstmt.executeQuery()) {
				if (rs.next())
					return extractAccountFromResultSet(rs);
			}
		}
		return null;
	}

	public Account getAccountByAccountNumber(long accountNumber) throws SQLException {
		String sql = "SELECT * FROM accounts WHERE account_number = ?";
		try (Connection conn = DatabaseUtil.getConnection(); PreparedStatement pstmt = conn.prepareStatement(sql)) {
			pstmt.setLong(1, accountNumber);
			try (ResultSet rs = pstmt.executeQuery()) {
				if (rs.next())
					return extractAccountFromResultSet(rs);
			}
		}
		return null;
	}

	public void updateBalance(long accountNumber, BigDecimal newBalance, Connection conn) throws SQLException {
		String sql = "UPDATE accounts SET balance = ? WHERE account_number = ?";
		try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
			pstmt.setBigDecimal(1, newBalance);
			pstmt.setLong(2, accountNumber);
			pstmt.executeUpdate();
		}
	}

	public void updateAccountStatus(long accountNumber, String status) throws SQLException {
		String sql = "UPDATE accounts SET status = ? WHERE account_number = ?";
		try (Connection conn = DatabaseUtil.getConnection(); PreparedStatement pstmt = conn.prepareStatement(sql)) {
			pstmt.setString(1, status);
			pstmt.setLong(2, accountNumber);
			pstmt.executeUpdate();
		}
	}

	private Account extractAccountFromResultSet(ResultSet rs) throws SQLException {
		Account account = new Account();
		account.setAccountNumber(rs.getLong("account_number"));
		account.setUserId(rs.getInt("user_id"));
		account.setBalance(rs.getBigDecimal("balance"));
		account.setStatus(rs.getString("status"));
		return account;
	}
}
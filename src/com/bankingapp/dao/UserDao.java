package com.bankingapp.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import com.bankingapp.model.User;
import com.bankingapp.util.DatabaseUtil;

public class UserDao {
	public void addUser(User user) throws SQLException {
		String sql = "INSERT INTO users (first_name, last_name, email, password, role) VALUES (?, ?, ?, ?, ?)";
		try (Connection conn = DatabaseUtil.getConnection();
				PreparedStatement pstmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
			pstmt.setString(1, user.getFirstName());
			pstmt.setString(2, user.getLastName());
			pstmt.setString(3, user.getEmail());
			pstmt.setString(4, user.getPassword());
			pstmt.setString(5, user.getRole());
			pstmt.executeUpdate();

			try (ResultSet generatedKeys = pstmt.getGeneratedKeys()) {
				if (generatedKeys.next()) {
					user.setUserId(generatedKeys.getInt(1));
				}
			}
		}
	}

	public User getUserByEmail(String email) throws SQLException {
		String sql = "SELECT * FROM users WHERE email = ?";
		try (Connection conn = DatabaseUtil.getConnection(); PreparedStatement pstmt = conn.prepareStatement(sql)) {
			pstmt.setString(1, email);
			try (ResultSet rs = pstmt.executeQuery()) {
				if (rs.next())
					return extractUserFromResultSet(rs);
			}
		}
		return null;
	}

	public List<User> getAllUsersByRole(String role) throws SQLException {
		List<User> users = new ArrayList<>();
		String sql = "SELECT * FROM users WHERE role = ?";
		try (Connection conn = DatabaseUtil.getConnection(); PreparedStatement pstmt = conn.prepareStatement(sql)) {
			pstmt.setString(1, role);
			try (ResultSet rs = pstmt.executeQuery()) {
				while (rs.next())
					users.add(extractUserFromResultSet(rs));
			}
		}
		return users;
	}

	public void updateUser(User user) throws SQLException {
		String sql = "UPDATE users SET first_name = ?, last_name = ?, email = ? WHERE user_id = ?";
		try (Connection conn = DatabaseUtil.getConnection(); PreparedStatement pstmt = conn.prepareStatement(sql)) {
			pstmt.setString(1, user.getFirstName());
			pstmt.setString(2, user.getLastName());
			pstmt.setString(3, user.getEmail());
			pstmt.setInt(4, user.getUserId());
			pstmt.executeUpdate();
		}
	}

	public void updatePassword(int userId, String newPassword) throws SQLException {
		String sql = "UPDATE users SET password = ?, status = 'active' WHERE user_id = ?";
		try (Connection conn = DatabaseUtil.getConnection(); PreparedStatement pstmt = conn.prepareStatement(sql)) {
			pstmt.setString(1, newPassword);
			pstmt.setInt(2, userId);
			pstmt.executeUpdate();
		}
	}

	private User extractUserFromResultSet(ResultSet rs) throws SQLException {
		User user = new User();
		user.setUserId(rs.getInt("user_id"));
		user.setFirstName(rs.getString("first_name"));
		user.setLastName(rs.getString("last_name"));
		user.setEmail(rs.getString("email"));
		user.setPassword(rs.getString("password"));
		user.setRole(rs.getString("role"));
		user.setStatus(rs.getString("status"));
		return user;
	}

	public User getUserById(int userId) throws SQLException {
		String sql = "SELECT * FROM users WHERE user_id = ?";
		try (Connection conn = DatabaseUtil.getConnection(); PreparedStatement pstmt = conn.prepareStatement(sql)) {
			pstmt.setInt(1, userId);
			try (ResultSet rs = pstmt.executeQuery()) {
				if (rs.next()) {
					return extractUserFromResultSet(rs);
				}
			}
		}
		return null;
	}
}
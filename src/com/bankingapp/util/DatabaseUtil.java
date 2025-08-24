package com.bankingapp.util;

import javax.naming.Context;
import javax.naming.InitialContext;
import javax.naming.NamingException;
import javax.sql.DataSource;
import java.sql.Connection;
import java.sql.SQLException;

public class DatabaseUtil {
	private static DataSource dataSource;

	static {
		try {
			Context initContext = new InitialContext();
			Context envContext = (Context) initContext.lookup("java:/comp/env");
			dataSource = (DataSource) envContext.lookup("jdbc/banking_db");
		} catch (NamingException e) {
			throw new RuntimeException("Cannot find DataSource", e);
		}
	}

	public static Connection getConnection() throws SQLException {
		return dataSource.getConnection();
	}
}
package com.bankingapp.controller;

import java.io.IOException;

import com.bankingapp.model.User;
import com.bankingapp.service.AuthService;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet(name = "AuthController", urlPatterns = { "/login", "/logout" })
public class AuthController extends HttpServlet {
	private final AuthService authService = new AuthService();

	@Override
	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		String email = request.getParameter("email");
		String password = request.getParameter("password");
		String role = request.getParameter("role");

		try {
			User user = authService.login(email, password, role);
			if (user != null) {
				HttpSession session = request.getSession();
				session.setAttribute("user", user);
				if ("admin".equals(role)) {
					response.sendRedirect(request.getContextPath() + "/admin?action=dashboard");
				} else {
					response.sendRedirect(request.getContextPath() + "/customer?action=dashboard");
				}
			} else {
				request.setAttribute("errorMessage", "Invalid credentials or role.");
				request.getRequestDispatcher("login.jsp").forward(request, response);
			}
		} catch (Exception e) {
			request.setAttribute("errorMessage", "An error occurred: " + e.getMessage());
			request.getRequestDispatcher("login.jsp").forward(request, response);
		}
	}

	@Override
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException {
		HttpSession session = request.getSession(false);
		if (session != null) {
			session.invalidate();
		}
		response.sendRedirect("login.jsp");
	}
}
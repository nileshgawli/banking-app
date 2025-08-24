package com.bankingapp.controller;

import java.io.IOException;

import com.bankingapp.model.User;

import jakarta.servlet.Filter;
import jakarta.servlet.FilterChain;
import jakarta.servlet.FilterConfig;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;
import jakarta.servlet.annotation.WebFilter;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebFilter("/customer/*")
public class PasswordChangeFilter implements Filter {

	@Override
	public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
			throws IOException, ServletException {
		HttpServletRequest httpRequest = (HttpServletRequest) request;
		HttpServletResponse httpResponse = (HttpServletResponse) response;
		HttpSession session = httpRequest.getSession(false);
		String changePasswordPath = httpRequest.getContextPath() + "/customer?action=changePasswordForm";

		User user = (session != null) ? (User) session.getAttribute("user") : null;
		String action = httpRequest.getParameter("action");

		if (user != null && "customer".equals(user.getRole()) && "temporary_password".equals(user.getStatus())) {
			if ("changePasswordForm".equals(action) || "changePassword".equals(action)) {
				chain.doFilter(request, response);
			} else {
				httpResponse.sendRedirect(changePasswordPath);
			}
		} else {
			chain.doFilter(request, response);
		}
	}

	@Override
	public void init(FilterConfig filterConfig) {
	}

	@Override
	public void destroy() {
	}
}
package com.example.taskshare.config;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

import com.example.taskshare.model.Member;

@Component
public class SessionGuard implements HandlerInterceptor {

	@Override
	public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler)
			throws Exception {
		HttpSession session = request.getSession(false);
		Member member = (session != null) ? (Member) session.getAttribute("member") : null;

		if (member == null) {
			response.sendRedirect(request.getContextPath() + "/login");
			return false;
		}

		request.setAttribute("member", member);
		return true;
	}
}

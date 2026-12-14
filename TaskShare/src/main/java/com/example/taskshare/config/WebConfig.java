package com.example.taskshare.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@Configuration
public class WebConfig implements WebMvcConfigurer {
	private final SessionGuard sessionGuard;
	@Override
	public void addInterceptors(InterceptorRegistry registry) {
		registry.addInterceptor(sessionGuard).addPathPatterns("/**")
		.excludePathPatterns("/login","/register","/error","/css/login.css");
	}
}

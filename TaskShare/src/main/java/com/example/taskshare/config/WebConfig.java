package com.example.taskshare.config;


@Configuration
public class WebConfig　implements WebMvcConfigurer {
	private final SessionGuard sessionGuard;
	@Override
	public void addInterceptors(InterceptorRegistry registry) {
		registry.addInterceptor(sessionGuard).addPathPatterns("/**").excludePathPatterns("/login");
	}
}

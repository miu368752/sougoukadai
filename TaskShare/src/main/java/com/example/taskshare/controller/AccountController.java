package com.example.taskshare.controller;

import jakarta.servlet.http.HttpSession;

import org.springframework.stereotype.Controller;
import org.springframework.validation.BindingResult;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import com.example.taskshare.form.LoginForm;

import lombok.RequiredArgsConstructor;

@Controller
@RequiredArgsConstructor

public class AccountController {
	/*--- ログイン画面表示リクエスト ---*/
	@GetMapping("/login")
	public String loginPage(@ModelAttribute LoginForm loginForm) {
		return "login";
	}
	
	@GetMapping("/")
	public String home(@ModelAttribute LoginForm loginForm) {
		return "redirect:/tasks";
	}


	@PostMapping("/login")
	public String login(
			@Validated @ModelAttribute LoginForm loginForm, 
			BindingResult result) {
		// 入力エラーがある場合にはログイン画面に戻す
				if (result.hasErrors()) {
					return "login";
				}
				
				// 正常な場合にタスク画面へ遷移する
				return "redirect:/tasks";
				}

	/*--- ログアウト「---*/
	@PostMapping("/logout")
	public String logout(HttpSession session) {
		session.invalidate();
		return "redirect:/login";
	}
		
		
}

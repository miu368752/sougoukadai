package com.example.taskshare.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;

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
	


}

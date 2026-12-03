package com.example.taskshare.controller;

import java.util.Optional;

import jakarta.servlet.http.HttpSession;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import com.example.taskshare.form.LoginForm;
import com.example.taskshare.form.RegistrationForm;
import com.example.taskshare.model.Member;
import com.example.taskshare.model.RegistrationResult;
import com.example.taskshare.service.MemberService;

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
	
	private final MemberService memberService;



	
	@PostMapping("/login")
	public String login(
			@Validated @ModelAttribute LoginForm loginForm, 
			BindingResult result,HttpSession session, Model model) {
		// 入力エラーがある場合にはログイン画面に戻す
				if (result.hasErrors()) {
					return "login";
				}
		Optional<Member> opt = memberService.login(loginForm.getEmail(), loginForm.getPassword());
		if (opt.isPresent()) {
			 session.setAttribute("member", opt.get());
			return "redirect:/tasks";
		} else {
			loginForm.setPassword(null);
			model.addAttribute("errorMessage", "メールアドレスまたはパスワードが正しくありません");
			return "login";}
		}
				

	/*--- ログアウト「---*/
	@PostMapping("/logout")
	public String logout(HttpSession session) {
		session.invalidate();
		return "redirect:/login";
	}
	
	/*---新規登録「---*/
	@GetMapping("/register")
	public String registerPage(@ModelAttribute RegistrationForm registrationForm) {
		return "register";
	}
	

	
//	新規登録画面での処理
	@PostMapping("/register")
	public String register(
			@Validated @ModelAttribute RegistrationForm registrationForm, 
			BindingResult result) {
		// 入力エラーがある場合にはログイン画面に戻す
				if (result.hasErrors()) {
					return "register";
				}
				
				RegistrationResult registrationResult =
						memberService.register(registrationForm);
				
				if(registrationResult ==RegistrationResult.SUCCESS) {
					return "redirect:/login";
				}
				
				if(registrationResult ==RegistrationResult.DUPLICATE_EMAIL) {
					result.rejectValue("email", "duplicate", "このメールアドレスは既に登録されています");
					return "register";
				}
				
				return "register";
				
	}
		
		
}

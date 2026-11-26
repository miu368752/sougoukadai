package com.example.taskshare.form;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

import lombok.Data;

@Data
public class LoginForm {
	@NotBlank( message="メールアドレスが空欄です。")
	@Email(message="メールアドレスの形式を確認してください。")
	@Size( max=254, message="メールアドレスは254文字以内で入力してください。")
	private String email;

	@NotBlank( message="パスワードが空欄です。")
	@Size(min=8, max=64, message="パスワードは8文字以上64文字以内で入力してください。")
	private String password;


}

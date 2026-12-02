package com.example.taskshare.service;

import java.util.Locale;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.example.taskshare.common.PasswordHasher;
import com.example.taskshare.form.RegistrationForm;
import com.example.taskshare.model.Member;
import com.example.taskshare.model.RegistrationResult;
import com.example.taskshare.repository.MemberRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class MemberService {

	private final MemberRepository memberRepository;
	private final PasswordHasher passwordHasher;

	public Optional<Member> login(String email, String password) {
		String normalizedEmail = email.trim().toLowerCase(Locale.ROOT);

		Optional<MemberRepository.Credential> opt = memberRepository.findByEmail(normalizedEmail);
		if (opt.isEmpty()) {
			return Optional.empty();
		}

		MemberRepository.Credential credential = opt.get();
		if (!passwordHasher.verify(password, credential.passwordHash())) {
			return Optional.empty();
		}

		return Optional.of(credential.member());
	}
	
	public RegistrationResult register(RegistrationForm form) {
		String email = form.getEmail().trim().toLowerCase(Locale.ROOT);
		form.setEmail(email);
		
		if (memberRepository.findByEmail(email).isPresent()) {
			return RegistrationResult.DUPLICATE_EMAIL;
		}
		
		String passwordHash = passwordHasher.hash(form.getPassword());
		
		boolean result = memberRepository.insert(form, passwordHash);
		
		if (result) {
			return RegistrationResult.SUCCESS;
		}
		
		throw new IllegalStateException("ユーザ登録に失敗しました");
	
	}
}

package com.example.taskshare.service;

import java.util.Locale;
import java.util.Optional;

import org.springframework.stereotype.Service; 

import com.example.taskshare.common.PasswordHasher;
import com.example.taskshare.model.Member;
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
}

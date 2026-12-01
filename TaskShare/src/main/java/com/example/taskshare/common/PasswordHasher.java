package com.example.taskshare.security;

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.security.spec.InvalidKeySpecException;

import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.PBEKeySpec;

import org.springframework.stereotype.Component;
/** 参考；https://www.casleydi.com/blog/engineer/153/*/
@Component
public class PasswordHasher {

	/** パスワードを安全にするためのアルゴリズム */
	private static final String ALGORITHM = "PBKDF2WithHmacSHA256";
	/** ストレッチング回数 */
	private static final int ITERATION_COUNT = 600000;
	/** 生成される鍵の長さ */
	private static final int KEY_LENGTH = 256;

	/**
	 * 平文のパスワードから「ソルト:ハッシュ」形式の文字列を生成します（ユーザ登録用）
	 */
	public String hash(String password) {
		byte[] salt = new byte[16];
		new SecureRandom().nextBytes(salt);
		byte[] hash = generateHash(password, salt);
		return toHex(salt) + ":" + toHex(hash);
	}

	/**
	 * 入力パスワードとDB保存済みの「ソルト:ハッシュ」を照合します（ログイン用）
	 */
	public boolean verify(String password, String storedHash) {
		if (password == null || storedHash == null || !storedHash.contains(":")) {
			return false;
		}
		String[] parts = storedHash.split(":");
		if (parts.length != 2) {
			return false;
		}
		byte[] salt = fromHex(parts[0]);
		byte[] expected = fromHex(parts[1]);
		byte[] actual = generateHash(password, salt);
		return MessageDigest.isEqual(expected, actual);
	}

	private byte[] generateHash(String password, byte[] salt) {
		char[] passCharAry = password.toCharArray();
		PBEKeySpec keySpec = new PBEKeySpec(passCharAry, salt, ITERATION_COUNT, KEY_LENGTH);

		SecretKeyFactory skf;
		try {
			skf = SecretKeyFactory.getInstance(ALGORITHM);
		} catch (NoSuchAlgorithmException e) {
			throw new RuntimeException(e);
		}

		SecretKey secretKey;
		try {
			secretKey = skf.generateSecret(keySpec);
		} catch (InvalidKeySpecException e) {
			throw new RuntimeException(e);
		}
		return secretKey.getEncoded();
	}

	private String toHex(byte[] bytes) {
		StringBuilder sb = new StringBuilder(bytes.length * 2);
		for (byte b : bytes) {
			sb.append(String.format("%02x", b & 0xff));
		}
		return sb.toString();
	}

	private byte[] fromHex(String hex) {
		int len = hex.length();
		byte[] data = new byte[len / 2];
		for (int i = 0; i < len; i += 2) {
			data[i / 2] = (byte) ((Character.digit(hex.charAt(i), 16) << 4)
					+ Character.digit(hex.charAt(i + 1), 16));
		}
		return data;
	}
}

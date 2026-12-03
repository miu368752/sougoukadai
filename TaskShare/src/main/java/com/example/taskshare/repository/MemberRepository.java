
package com.example.taskshare.repository;

import java.util.List;
import java.util.Map;
import java.util.Optional;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import com.example.taskshare.form.RegistrationForm;
import com.example.taskshare.model.Member;

import lombok.RequiredArgsConstructor;

@Repository
@RequiredArgsConstructor
public class MemberRepository {

	private final JdbcTemplate jdbcTemplate;

	public record Credential(Member member, String passwordHash) {
	}

	public Optional<Credential> findByEmail(String email) {

		String sql =
				" SELECT u.id, u.display_name, u.email, u.password_hash, u.team_id, t.name AS team_name " +
				" FROM users u " +
				" INNER JOIN teams t ON u.team_id = t.id " +
				" WHERE u.email = ? ";

		List<Map<String, Object>> list = jdbcTemplate.queryForList(sql, email);
		if (list.isEmpty()) {
			return Optional.empty();
		}

		Map<String, Object> one = list.get(0);
		Member member = new Member();
		member.setId(((Number) one.get("id")).intValue());
		member.setDisplayName((String) one.get("display_name"));
		member.setEmail((String) one.get("email"));
		member.setTeamId(((Number) one.get("team_id")).intValue());
		member.setTeamName((String) one.get("team_name"));
		String passwordHash = (String) one.get("password_hash");

		return Optional.of(new Credential(member, passwordHash));
	}
	
	public boolean insert(RegistrationForm form, String passwordHash) {
		String sql =
			"INSERT INTO users(display_name, email, password_hash, team_id) values(?, ?, ? ,?)";

		int result = jdbcTemplate.update(
				sql,
				form.getDisplayName(),
				form.getEmail(),
				passwordHash,
				1);
		
		return result ==1;
	}
}

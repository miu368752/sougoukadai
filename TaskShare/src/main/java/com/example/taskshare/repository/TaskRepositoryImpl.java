package com.example.taskshare.repository;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import com.example.taskshare.form.TaskForm;

import lombok.RequiredArgsConstructor;

@Repository
@RequiredArgsConstructor
public class TaskRepositoryImpl implements TaskRepository {

	private final JdbcTemplate jbdcTemplate;
	
	@Override
	//long memberId, 横流し
	public void insert(TaskForm form,Integer memberId) {
		
		String sql=
				"INSERT INTO tasks"+
		        "(content,due_date,status,assignee_id)"+
				"VALUES(?,?,?,?)";
		
		jbdcTemplate.update
		(sql,form.getContent(),
				form.getDue_date(),
				"TODO",
				memberId
				);
		

	}
public void delete(Integer id,Integer teamId) {
		
		String sql=
				"DELETE tasks FROM tasks "+
		        "INNER JOIN users ON tasks.assignee_id=users.id "+
				"WHERE tasks.id=? AND users.team_id=? ";
		
		jbdcTemplate.update
		(sql,id,teamId
				);
		

	}
}

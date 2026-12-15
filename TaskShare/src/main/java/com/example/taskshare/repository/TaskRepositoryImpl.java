package com.example.taskshare.repository;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import com.example.taskshare.form.TaskForm;
import com.example.taskshare.model.Member;

import lombok.RequiredArgsConstructor;

@Repository
@RequiredArgsConstructor
public class TaskRepositoryImpl implements TaskRepository {

	private final JdbcTemplate jbdcTemplate;
	
	@Override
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
public void delete(TaskForm form,Integer memberId) {
		
		String sql=
				"DELETE FROM tasks"+
		        "(content,due_date,status,assignee_id)"+
				"VALUES(?,?,?,?)";
		
		jbdcTemplate.update
		(sql,form.getContent(),
				form.getDue_date(),
				"TODO",
				memberId
				);}
		


	@Override
	public boolean update(Member member,long id,TaskForm form) {
		
		String sql２ =
				" UPDATE             " + 
				"  tasks         " + 
				" SET                " + 
				"   content = ? ,    " + 
				"   due_date = ? , " + 
				"   status = ?  " + 
				" WHERE              " + 
				"   id = ?    ";
		
		int count=jbdcTemplate.update
		(sql２,form.getContent(),
				form.getDue_date(),
				form.getStatus(),
				id
				);
		
		return count>0;

	}
	@Override
public boolean delete(Member member,long id) {
		
		String sql=
				"DELETE tasks FROM tasks "+
		        "INNER JOIN users ON tasks.assignee_id=users.id "+
				"WHERE tasks.id=? AND users.team_id=? ";
		
		int count=
				jbdcTemplate.update
		(sql,id,member.getTeamId()
				);
		return count>0;
		
}}

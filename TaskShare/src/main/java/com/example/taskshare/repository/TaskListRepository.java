package com.example.taskshare.repository;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import com.example.taskshare.model.TaskList;

@Repository
public class TaskListRepository {

	private final JdbcTemplate jdbcTemplate;
	
	public TaskListRepository(JdbcTemplate jdbcTemplate) {
		this.jdbcTemplate = jdbcTemplate;
	}
	
	public List<TaskList> findByTeamId(Integer teamId){
		
		String sql = """
				SELECT
				    t.id,
				    t.content,
				    t.due_date,
				    t.status,
				    t.assignee_id,
				    u.display_name AS assignee_name
				FROM tasks t
				INNER JOIN users u ON t.assignee_id = u.id
				WHERE u.team_id = ?
				ORDER BY
				    CASE
				        WHEN t.status IN ('TODO', 'DOING') THEN 1
				        WHEN t.status = 'DONE' THEN 2
				        ELSE 3
				    END,
				    t.due_date ASC,
				    t.id ASC
				""";
		
		List<TaskList> tasks = jdbcTemplate.query(
				sql, 
				(rs, rowNum) -> mapTaskList(rs),
				teamId
		);
		
		return tasks;
	}
	
	private TaskList mapTaskList(ResultSet rs) throws SQLException {
		TaskList tasklist = new TaskList();
		
		tasklist.setId(rs.getInt("id"));
		
		tasklist.setContent(rs.getString("content"));
		
		java.sql.Date dueDate = rs.getDate("due_date");
		if(dueDate != null) {
			tasklist.setDueDate(dueDate.toLocalDate());
		}
		
		tasklist.setStatus(rs.getString("status"));
		tasklist.setAssigneeId(rs.getInt("assignee_id"));
		tasklist.setAssigneeName(rs.getString("assignee_name"));
		
		return tasklist;
	}
}

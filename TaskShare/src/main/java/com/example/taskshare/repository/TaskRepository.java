package com.example.taskshare.repository;

import com.example.taskshare.form.TaskForm;

public interface TaskRepository {
	
	void insert(TaskForm form,Integer memberId);
	void delete(TaskForm form,Integer memberId);
}

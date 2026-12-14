package com.example.taskshare.repository;

import com.example.taskshare.form.TaskForm;
import com.example.taskshare.model.Member;

public interface TaskRepository {
	
	void insert(TaskForm form,Integer memberId);



	
	boolean update(Member member,long id,TaskForm form);

	boolean delete(Member member,long id);



}

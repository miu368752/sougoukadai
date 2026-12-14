package com.example.taskshare.service;

import org.springframework.stereotype.Service;

import com.example.taskshare.form.TaskForm;
import com.example.taskshare.model.Member;

@Service
public interface TaskService {
	
	
	void create(TaskForm form,Member member);
	void delete(Integer id,Member member);
	
	//boolean update(Member member,long id,TaskForm form);
	
	//boolean delete(Member member,long id);

}

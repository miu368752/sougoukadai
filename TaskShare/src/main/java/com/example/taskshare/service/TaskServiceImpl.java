package com.example.taskshare.service;



import org.springframework.stereotype.Service;

import com.example.taskshare.form.TaskForm;
import com.example.taskshare.model.Member;
import com.example.taskshare.repository.TaskRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class TaskServiceImpl implements TaskService {
	
	private final TaskRepository repository;
	
	@Override
	
	public void create(TaskForm form,Member member){
		
		repository.insert(form,member.getId());
	}
	
	@Override
	
	public void delete(Integer id,Member member){
		
		repository.delete(id, member.getTeamId());
	}


}

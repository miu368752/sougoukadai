package com.example.taskshare.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.taskshare.model.TaskList;
import com.example.taskshare.repository.TaskListRepository;

@Service
public class TaskListService {

	private final TaskListRepository taskListRepository;
	
	public TaskListService(TaskListRepository taskListRepository) {
		this.taskListRepository = taskListRepository;
	}
	
	public List<TaskList> getTasksByTeamId(Integer teamId){
		return taskListRepository.findByTeamId(teamId);
	}
}

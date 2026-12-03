package com.example.taskshare.model;

import java.time.LocalDate;

import lombok.Data;

@Data
public class TaskList {

	private Integer id;
	private String content;
	private LocalDate dueDate;
	private String status;
	private Integer assigneeId;
	private String assigneeName;
}

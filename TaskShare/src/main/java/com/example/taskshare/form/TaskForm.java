package com.example.taskshare.form;

import java.time.LocalDate;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import org.springframework.format.annotation.DateTimeFormat;

import lombok.Data;

@Data
public class TaskForm {
		
	    
	    
	    @NotBlank(message="入力してください。")
		@Size(max=200, message="200文字以内で入力してください。")
		private String content;
	    
	    @NotNull(message="入力してください。")
	    @DateTimeFormat(pattern = "yyyy-MM-dd")
		private LocalDate due_date;
	    
	    private String status;
	    
	    private Long assignee;
		
	    private Long id;

}

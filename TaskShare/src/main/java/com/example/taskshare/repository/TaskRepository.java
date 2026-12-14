package com.example.taskshare.repository;

import com.example.taskshare.form.TaskForm;
import com.example.taskshare.model.Member;

public interface TaskRepository {
	
	void insert(TaskForm form,Integer memberId);
<<<<<<< HEAD
	void delete(Integer id,Integer teamId);
=======
	
	boolean update(Member member,long id,TaskForm form);
>>>>>>> db722a1db0c739273068336b99f94fc72f2a22bd
}

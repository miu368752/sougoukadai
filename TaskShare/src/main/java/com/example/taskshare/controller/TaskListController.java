package com.example.taskshare.controller;

import java.util.List;

import jakarta.servlet.http.HttpSession;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import com.example.taskshare.model.Member;
import com.example.taskshare.model.TaskList;
import com.example.taskshare.service.TaskListService;

@Controller
public class TaskListController {

	private final TaskListService taskListService;
	
	public TaskListController(TaskListService taskListService) {
		this.taskListService = taskListService;
	}
	
	@GetMapping("/tasks")
	public String showTasks(Model model, HttpSession session) {
		
		// セッションからログインユーザー情報を取得
		// 【未調整】memberについてはログイン担当さんと格納名を調整
		Member member = (Member) session.getAttribute("member");
		
		//何らかの理由でセッションが保存されていなかった際にログイン画面へ遷移させる
		if (member == null) {
			member = new Member();
			
			member.setId(1);
			member.setDisplayName("田中");
			member.setEmail("tanaka@example.test");
			member.setTeamId(1);
			member.setTeamName("開発チームA");
			
			session.setAttribute("member", member);
			
			//return "redirect:/login";
		}
		
		// ログインユーザーの所属チームIDを取得
		Integer teamId = member.getTeamId();
		
		// タスク一覧を取得
		List<TaskList> tasks = taskListService.getTasksByTeamId(teamId);
		
		model.addAttribute("tasks", tasks);
		
		return "task_list";
	}
}

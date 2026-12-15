package com.example.taskshare.controller;


import jakarta.servlet.http.HttpSession;

import org.springframework.stereotype.Controller;
import org.springframework.validation.BindingResult;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.example.taskshare.form.TaskForm;
import com.example.taskshare.model.Member;
import com.example.taskshare.model.TaskList;
import com.example.taskshare.service.TaskService;

import lombok.RequiredArgsConstructor;

@Controller
@RequiredArgsConstructor
public class TaskController {
	
	private final TaskService service;
	
	/*--- 作成画面から一覧画面表示リクエスト ---*/
	@GetMapping("/tasks_create")
	public String showcreateForm(
		 @ModelAttribute ("taskForm")TaskForm form){
		return "tasks_create";
	}
	
	/*--- 作成リクエスト ---*/
	@PostMapping("/tasks_create")
	public String create(
		@Validated @ModelAttribute  ("taskForm")TaskForm form,
		BindingResult result,
		HttpSession session) {

	// 入力エラーがある場合には登録画面に戻す
	if (result.hasErrors()) {
		return "tasks_create";	
	}
	
	Member member=(Member)session.getAttribute("member");
	
	 service.create(form,member);


     // 正常な場合に 一覧画面に 遷移する
     return "redirect:/tasks";
	}
	
	
	/*--- 一覧画面から更新画面表示リクエスト ---*/
	@GetMapping("/tasks_update")
	public String showupdateForm(
		 @ModelAttribute ("taskForm")TaskForm form){
		return "tasks_update";
	}
		
	
	
	/*--- 更新リクエスト ---*/
	@PostMapping("/tasks_update")
	public String update(
		@Validated @ModelAttribute  ("taskForm")TaskForm form,
		BindingResult result,
		HttpSession session) {

	// 入力エラーがある場合には更新画面に戻す
	if (result.hasErrors()) {
		return "tasks_update";	
	}
	
	Member member=(Member)session.getAttribute("member");
	Long id=form.getId();
	
	 service.update(member,id,form);


     // 正常な場合に 一覧画面に 遷移する
     return "redirect:/tasks";
	}
	/*--- 削除画面表示リクエスト ---*/
	@GetMapping("/tasks_delete")
	public String showdeleteForm(
		 @ModelAttribute ("taskForm")TaskList task){
		return "tasks_delete";
	}
	
	/*--- 削除画面から一覧画面表示リクエスト ---*/
	@PostMapping("/tasks_delete")
	public String delete(
		@RequestParam("id") long id, HttpSession session) {

	
	Member member=(Member)session.getAttribute("member");
	
	 service.delete(member,id);


     // 正常な場合に 一覧画面に 遷移する
     return "redirect:/tasks";
	}
	
}
	
	
	
	
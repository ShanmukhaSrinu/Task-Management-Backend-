package com.example.taskmanagement.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.taskmanagement.payload.TaskDto;
import com.example.taskmanagement.repository.TaskRepository;
import com.example.taskmanagement.service.TaskService;

@RestController
@RequestMapping("/api")
public class TaskController {



	@Autowired 
	private TaskService service;

	
	//save the task( assigning task to user)
	@PostMapping("/{user_id}/tasks")
	public  ResponseEntity<TaskDto>  saveTask(@PathVariable Long user_id,@RequestBody TaskDto taskdto) {
		return new ResponseEntity<>(service.saveTask(user_id,taskdto),HttpStatus.CREATED);
	}
	
	//get all tasks based on user_id
	@GetMapping("/{user_id}/tasks")
	public ResponseEntity<List<TaskDto>> getAllTasks(@PathVariable Long user_id){
		return new ResponseEntity<>(service.getAllTasks(user_id),HttpStatus.ACCEPTED);
	}
	
	// get specific task based on user_id
	@GetMapping("/{user_id}/tasks/{task_id}")
	public ResponseEntity<TaskDto> getTask(@PathVariable Long user_id,@PathVariable Long task_id){
		return new ResponseEntity<>(service.getTask(user_id, task_id),HttpStatus.OK);
	}
	
	//delete specific task based on user_id
	@DeleteMapping("/{user_id}/tasks/{task_id}")
	public ResponseEntity<String>  deleteTask(@PathVariable Long user_id,@PathVariable Long task_id){
		 service.deleteTask(user_id,task_id);
		 return new ResponseEntity<>("Task deleted successfully",HttpStatus.OK);
	}
  
	
}

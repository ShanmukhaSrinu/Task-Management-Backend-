package com.example.taskmanagement.service;



import java.util.List;

import com.example.taskmanagement.payload.TaskDto;


public interface TaskService {

	public TaskDto saveTask(Long user_id, TaskDto taskdto);

	public List<TaskDto> getAllTasks(Long user_id);
	
	public TaskDto getTask(Long user_id,Long task_id);

	public void deleteTask(Long user_id, Long task_id); 
}

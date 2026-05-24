package com.example.taskmanagement.service.implementation;

import java.util.List;
import java.util.stream.Collectors;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.taskmanagement.exception.APIException;
import com.example.taskmanagement.exception.TaskNotFound;
import com.example.taskmanagement.exception.UserNotFound;
import com.example.taskmanagement.models.task;
import com.example.taskmanagement.models.users;
import com.example.taskmanagement.payload.TaskDto;
import com.example.taskmanagement.repository.TaskRepository;
import com.example.taskmanagement.repository.UserRepository;
import com.example.taskmanagement.service.TaskService;


@Service
public class TaskServiceimplementation implements TaskService {

	@Autowired
	private ModelMapper modelMapper;
	
	@Autowired
	private UserRepository userrepo;
	
	@Autowired
	private TaskRepository taskrepo;
	
	//save task
	@Override
	public TaskDto saveTask(Long user_id, TaskDto taskdto) {
	users user=userrepo.findById(user_id).orElseThrow(
			()->new UserNotFound(String.format("User Id %d not found", user_id)
					));		
	// converting TaskDto to TaskEntity 
	task t=modelMapper.map(taskdto, task.class);
	// setting user data based on user_id
	t.setUser(user);
	// after setting the user , we are storing the data in DB 
	task savedtask=taskrepo.save(t);
	// converting savedTask to TaskDto
	return modelMapper.map(savedtask, TaskDto.class);
	
	}

	
	// get all tasks based on user_id
	@Override
	public List<TaskDto> getAllTasks(Long user_id) {
		userrepo.findById(user_id).orElseThrow(
				()->new UserNotFound(String.format("User Id %d not found", user_id)
						));
		List<task> tasks=taskrepo.findAllByUser_Id(user_id); 
		// converting allTasks into taskDto's
		return tasks.stream().map(
		t-> modelMapper.map(t,TaskDto.class)
		).collect(Collectors.toList());
	}

	// get specific task based on user_id;
	@Override
	public TaskDto getTask(Long user_id, Long task_id) {
		// checking user_id
	users user=	userrepo.findById(user_id).orElseThrow(
				()->new UserNotFound(String.format("User Id %d not found", user_id)
						));
		// checking task_id
		task t=taskrepo.findById(task_id).orElseThrow(
				()->new TaskNotFound(String.format("Task Id %d not found", task_id))
				);
		
		// checking weather task_id is belongs to user_id or not
		if(user.getId()!=t.getUser().getId()) {
			throw new APIException(String.format("Task Id %d is not belongs to User Id %d", task_id,user_id));
		}
		
		return modelMapper.map(t, TaskDto.class);
	}

 
	@Override
	public void deleteTask(Long user_id, Long task_id) {
		// checking user_id
		users user=	userrepo.findById(user_id).orElseThrow(
					()->new UserNotFound(String.format("User Id %d not found", user_id)
							));
			// checking task_id
			task t=taskrepo.findById(task_id).orElseThrow(
					()->new TaskNotFound(String.format("Task Id %d not found", task_id))
					);
			
			// checking weather task_id is belongs to user_id or not
			if(user.getId()!=t.getUser().getId()) {
				throw new APIException(String.format("Task Id %d is not belongs to User Id %d", task_id,user_id));
			}
			
			
		// delete task
		taskrepo.deleteById(task_id);
		
		
	}

} 

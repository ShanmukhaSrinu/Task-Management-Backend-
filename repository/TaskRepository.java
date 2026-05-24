package com.example.taskmanagement.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.taskmanagement.models.task;

public interface TaskRepository extends JpaRepository<task, Long> {


	List<task> findAllByUser_Id(Long user_id);

}

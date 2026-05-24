package com.example.taskmanagement.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.taskmanagement.models.users;

public interface UserRepository  extends JpaRepository<users, Long>{

}

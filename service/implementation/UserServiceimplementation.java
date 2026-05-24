package com.example.taskmanagement.service.implementation;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.taskmanagement.models.users;
import com.example.taskmanagement.payload.UserDto;
import com.example.taskmanagement.repository.UserRepository;
import com.example.taskmanagement.service.UserService;


@Service
public class UserServiceimplementation implements UserService {

	@Autowired
	private UserRepository repo;
	
	
	
	@Override
	public UserDto createUser(UserDto userdto) {
		// userDto is not an entity of Users
		users user=userDtotoEntity(userdto); //convert userDto to userEntity to store data
	users saveduser=repo.save(user);
	 return userEntitytoUserDto(saveduser); //convert savedUser to userDto
		
	}
	

	// converting userDto to UserEntity
	private users userDtotoEntity(UserDto userdto) {
		users user=new users();
		 user.setName(userdto.getName());
		 user.setEmail(userdto.getEmail());
		 user.setPassword(userdto.getPassword());
		 return user;
	}
	
	// converting UserEntity to UserDto
	private UserDto userEntitytoUserDto(users saveduser) {
		UserDto userdto=new UserDto();
		userdto.setId(saveduser.getId());
		userdto.setName(saveduser.getName());
		userdto.setEmail(saveduser.getEmail());
		userdto.setPassword(saveduser.getPassword());
		return userdto;
	}

}
